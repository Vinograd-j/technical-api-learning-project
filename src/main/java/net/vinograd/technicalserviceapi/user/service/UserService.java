package net.vinograd.technicalserviceapi.user.service;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.user.dto.CreatedDTO;
import net.vinograd.technicalserviceapi.user.dto.UserDTO;
import net.vinograd.technicalserviceapi.user.mapper.ModelDTOMapper;
import net.vinograd.technicalserviceapi.user.model.User;
import net.vinograd.technicalserviceapi.user.repository.UserJpaRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserJpaRepository repository;

    private final PasswordEncoder passwordEncoder;

    @Transactional
    public CreatedDTO createNewUser(String login, String password) {
        if (repository.existsByLogin(login))
            throw new IllegalArgumentException("Login already exists");

        User user = new User(
                login,
                passwordEncoder.encode(password),
                User.Role.CUSTOMER
        );

        repository.save(user);

        return ModelDTOMapper.mapToCreatedDTO(user);
    }

    @Transactional(readOnly = true)
    public UserDTO findById(UUID id) {
        User user = repository.findById(id).orElseThrow();

        return ModelDTOMapper.mapToDTO(user);
    }

    @Transactional
    public void changeRole(UUID id, User.Role role) {
        User user = repository.findById(id).orElseThrow();
        user.role = role;
    }

    @Transactional
    public UserDTO findByLogin(String login) {
        User user = repository.findByLogin(login).orElseThrow();

        return ModelDTOMapper.mapToDTO(user);
    }

    @Transactional(readOnly = true)
    public boolean existsByLogin(String login) {
        return repository.existsByLogin(login);
    }

}