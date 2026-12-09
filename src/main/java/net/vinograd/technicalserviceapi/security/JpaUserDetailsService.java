package net.vinograd.technicalserviceapi.security;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.user.model.User;
import net.vinograd.technicalserviceapi.user.repository.UserJpaRepository;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@NullMarked
@RequiredArgsConstructor
public class JpaUserDetailsService implements UserDetailsService {

    private final UserJpaRepository userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = this.userService.findByLogin(username).orElseThrow();
        return new JpaUserDetails(user.getLogin(), user.getPassword(), user.getRole(), user.getId());
    }

}