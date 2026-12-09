package net.vinograd.technicalserviceapi.security.totp.authentication;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.vinograd.technicalserviceapi.security.JpaUserDetails;
import net.vinograd.technicalserviceapi.security.totp.token.TotpAuthenticationToken;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.FactorGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

import java.io.IOException;
import java.util.Objects;

public class TotpAuthenticationFilter extends AbstractAuthenticationProcessingFilter {

    public TotpAuthenticationFilter(AuthenticationManager authenticationManager, SecurityContextRepository repository) {
        super(PathPatternRequestMatcher.withDefaults().matcher(HttpMethod.POST, "/mfa/verify"), authenticationManager);
        setMfaEnabled(true);
        setSecurityContextRepository(repository);
    }

    @Override
    @NullMarked
    public @Nullable Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException, IOException, ServletException {
        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();

        if (authentication == null)
            throw new AuthenticationCredentialsNotFoundException("Authentication object is null");

        boolean hasPasswordAuthority =
                authentication.getAuthorities().stream().anyMatch(a -> Objects.equals(a.getAuthority(),
                        FactorGrantedAuthority.PASSWORD_AUTHORITY));

        if (!authentication.isAuthenticated() || !hasPasswordAuthority)
            throw new AuthenticationCredentialsNotFoundException("Authentication doesnt have password authority");

        JpaUserDetails principal = (JpaUserDetails) authentication.getPrincipal();

        TotpAuthenticationToken token = new TotpAuthenticationToken(principal, request.getParameter("code"));

        return getAuthenticationManager().authenticate(token);
    }

}