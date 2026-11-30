package net.vinograd.technicalserviceapi.user.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "app_user")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class User {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private String login;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    public Role role;

    public User(String login, String encodedPassword, Role role) {
        this.id = UUID.randomUUID();
        this.login = login;
        this.password = encodedPassword;
        this.role = role;
    }

    public enum Role {
        CUSTOMER, ADMIN, TECHNICIAN, SENIOR_TECHNICIAN
    }

}