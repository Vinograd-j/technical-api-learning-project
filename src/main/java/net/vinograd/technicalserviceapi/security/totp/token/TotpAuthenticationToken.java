package net.vinograd.technicalserviceapi.security.totp.token;

import lombok.Getter;
import net.vinograd.technicalserviceapi.security.JpaUserDetails;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.List;

@Getter
public class TotpAuthenticationToken extends AbstractAuthenticationToken {

    private final JpaUserDetails principal;

    private final String totpCode;

    private TotpAuthenticationToken(Builder builder) {
        super(builder);

        this.principal = builder.principal;
        this.totpCode = builder.totpCode;
    }

    public TotpAuthenticationToken(JpaUserDetails principal, String totpCode) {
        super(List.of());
        this.principal = principal;
        this.totpCode = totpCode;
        setAuthenticated(false);
    }

    public TotpAuthenticationToken(JpaUserDetails principal, @Nullable Collection<? extends GrantedAuthority> authorities) {
        super(authorities);
        this.principal = principal;
        this.totpCode = null;
        setAuthenticated(true);
    }

    @Override
    public @Nullable String getCredentials() {
        return totpCode;
    }

    @Override
    @NonNull
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static class Builder extends AbstractAuthenticationBuilder<@NonNull Builder> {

        private JpaUserDetails principal;

        private String totpCode;

        protected Builder(TotpAuthenticationToken token) {
            super(token);

            this.principal = token.principal;
            this.totpCode = token.totpCode;
        }

        @Override
        public Builder principal(@Nullable Object principal) {
            this.principal = (JpaUserDetails) principal;
            return this;
        }

        @Override
        public Builder credentials(Object credentials) {
            this.totpCode = (String) credentials;
            return this;
        }

        @Override
        @NonNull
        public Authentication build() {
            return new TotpAuthenticationToken(this);
        }
    }

}