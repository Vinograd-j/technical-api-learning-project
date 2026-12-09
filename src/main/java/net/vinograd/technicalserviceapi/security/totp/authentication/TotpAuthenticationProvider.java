package net.vinograd.technicalserviceapi.security.totp.authentication;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.exception.TotpRuinedException;
import net.vinograd.technicalserviceapi.security.JpaUserDetails;
import net.vinograd.technicalserviceapi.security.totp.token.TotpAuthenticationToken;
import net.vinograd.technicalserviceapi.totp.service.TotpCredentialService;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.FactorGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TotpAuthenticationProvider implements AuthenticationProvider {

    private final TotpCredentialService credentialService;

    @Override
    @NullMarked
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        TotpAuthenticationToken token = (TotpAuthenticationToken) authentication;

        String totpCode = token.getTotpCode();
        JpaUserDetails principal = token.getPrincipal();

        if (totpCode == null || principal == null)
            throw new TotpRuinedException(TotpRuinedException.Reason.WRONG_CODE);

        boolean verify = this.credentialService.verify(principal.getUserId(), totpCode);

        if (!verify)
            throw new TotpRuinedException(TotpRuinedException.Reason.WRONG_CODE);

        return new TotpAuthenticationToken(principal, List.of(FactorGrantedAuthority.fromAuthority("TOTP_FACTOR")));
    }

    @Override
    @NullMarked
    public boolean supports(Class<?> authentication) {
        return TotpAuthenticationToken.class.isAssignableFrom(authentication);
    }

}