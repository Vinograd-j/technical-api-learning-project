package net.vinograd.technicalserviceapi.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.security.totp.authentication.TotpAuthenticationFilter;
import net.vinograd.technicalserviceapi.security.totp.authentication.TotpAuthenticationProvider;
import net.vinograd.technicalserviceapi.totp.service.TotpCredentialService;
import net.vinograd.technicalserviceapi.user.repository.UserJpaRepository;
import net.vinograd.technicalserviceapi.user.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.authorization.DefaultAuthorizationManagerFactory;
import org.springframework.security.authorization.RequiredAuthoritiesAuthorizationManager;
import org.springframework.security.authorization.RequiredAuthoritiesRepository;
import org.springframework.security.config.annotation.authorization.EnableMultiFactorAuthentication;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.FactorGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.session.ChangeSessionIdAuthenticationStrategy;
import org.springframework.security.web.context.DelegatingSecurityContextRepository;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.RequestAttributeSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Configuration
@EnableWebSecurity
@EnableMultiFactorAuthentication(authorities = {})
@RequiredArgsConstructor
public class SecurityConfiguration {

    private final String TOTP_AUTHORITY = "TOTP_FACTOR";

    private final TotpCredentialService totpCredentialService;


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           RequiredAuthoritiesRepository requiredAuthoritiesRepository,
                                           SecurityContextRepository securityContextRepository,
                                           TotpAuthenticationProvider totpAuthenticationProvider,
                                           UserDetailsService userDetailsService,
                                           PasswordEncoder passwordEncoder)
    {
        var mfa = new DefaultAuthorizationManagerFactory<>();
        mfa.setAdditionalAuthorization(new RequiredAuthoritiesAuthorizationManager<>(
                requiredAuthoritiesRepository
        ));

        var totpFilter = new TotpAuthenticationFilter(new ProviderManager(totpAuthenticationProvider), securityContextRepository);
        totpFilter.setAuthenticationSuccessHandler((request, response, authentication) -> response.setStatus(200));
        totpFilter.setAuthenticationFailureHandler((req, res, exception) -> res.setStatus(401));
        totpFilter.setSessionAuthenticationStrategy(new ChangeSessionIdAuthenticationStrategy());

        return http
                .authenticationProvider(daoAuthenticationProvider(userDetailsService, passwordEncoder))
                .csrf(CsrfConfigurer::disable)
                .authorizeHttpRequests(request -> request
                        .requestMatchers("/api/**").access(mfa.authenticated())
                        .requestMatchers("/management/**").access(mfa.hasAuthority("TECHNICIAN"))
                        .requestMatchers("/private").access(mfa.hasAuthority("ADMIN"))
                        .requestMatchers("/login").permitAll()
                        .requestMatchers("/totp/**").access(mfa.authenticated())
                ).formLogin(form -> form
                        .successHandler((req, res, auth) -> res.setStatus(200))
                ).addFilterAfter(totpFilter, UsernamePasswordAuthenticationFilter.class).addFilterBefore(new OncePerRequestFilter() {
                    @Override
                    protected void doFilterInternal(
                            HttpServletRequest request,
                            HttpServletResponse response,
                            FilterChain filterChain
                    ) throws ServletException, IOException {

                        Authentication auth = SecurityContextHolder
                                .getContext()
                                .getAuthentication();

                        System.out.println("Request: " + request.getRequestURI());

                        if (auth != null) {
                            System.out.println("User: " + auth.getName());
                            System.out.println("Authorities: " + auth.getAuthorities());
                        }

                        filterChain.doFilter(request, response);
                    }
                }, AuthorizationFilter.class)
                .build();
    }

    @Bean
    RequiredAuthoritiesRepository requiredAuthoritiesRepository(UserService userService) {
        return username -> {
            UUID uuid = userService.findByLogin(username).getId();

            return totpCredentialService.isEnabled(uuid) ?
                    List.of(FactorGrantedAuthority.PASSWORD_AUTHORITY, TOTP_AUTHORITY) :
                    List.of(FactorGrantedAuthority.PASSWORD_AUTHORITY);
        };
    }

    @Bean
    SecurityContextRepository securityContextRepository() {
        return new DelegatingSecurityContextRepository(
                new RequestAttributeSecurityContextRepository(),
                new HttpSessionSecurityContextRepository()
        );
    }

    @Bean
    public UserDetailsService userDetailsService(UserJpaRepository userJpaRepository) {
        return new JpaUserDetailsService(userJpaRepository);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    DaoAuthenticationProvider daoAuthenticationProvider(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        var provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

}