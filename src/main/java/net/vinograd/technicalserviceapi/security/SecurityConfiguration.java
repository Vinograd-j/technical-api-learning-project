package net.vinograd.technicalserviceapi.security;

import net.vinograd.technicalserviceapi.user.repository.UserJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authorization.AuthorizationManagerFactories;
import org.springframework.security.authorization.RequiredFactor;
import org.springframework.security.config.annotation.authorization.EnableMultiFactorAuthentication;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import java.time.Duration;

@Configuration
@EnableWebSecurity
@EnableMultiFactorAuthentication(authorities = {})
public class SecurityConfiguration {

    private final String TOTP_AUTHORITY = "TOTP_FACTOR";

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        var mfa = AuthorizationManagerFactories.multiFactor()
                .requireFactors(builder -> builder.requireFactor((factor) -> factor.passwordAuthority().validDuration(Duration.ofMinutes(15)))
                       .requireFactor(RequiredFactor.Builder::passwordAuthority)
                       .requireFactor(factor -> factor.authority(TOTP_AUTHORITY))).build();

        return http
                .csrf(CsrfConfigurer::disable)
                .authorizeHttpRequests(request -> request
                        .requestMatchers("/api/**").permitAll()
                        .requestMatchers("/management/**").access(mfa.hasAuthority("TECHNICIAN"))
                        .requestMatchers("/private").access(mfa.hasAuthority("ADMIN"))
                        .requestMatchers("/login").permitAll()
                ).formLogin(form -> form
                        .loginPage("/login")
                        .successHandler((req, res, auth) -> res.sendRedirect("/mfa"))
                ).build();
    }

    @Bean
    public UserDetailsService userDetailsService(UserJpaRepository userJpaRepository) {
        return new JpaUserDetailsService(userJpaRepository);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}