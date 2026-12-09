package net.vinograd.technicalserviceapi.security;

import lombok.Getter;
import net.vinograd.technicalserviceapi.user.model.User;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@NullMarked
public class JpaUserDetails implements UserDetails, CredentialsContainer {

    @Getter
    private final UUID userId;

    private final String username;

    @Nullable
    private String password;

    private final List<GrantedAuthority> authorities;

    public JpaUserDetails(String username, String password, User.Role role, UUID userId) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.authorities = List.of(new SimpleGrantedAuthority(role.name().toUpperCase()));
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public void eraseCredentials() {
        this.password = null;
    }


}