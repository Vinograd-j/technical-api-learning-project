package net.vinograd.technicalserviceapi.security.totp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.vinograd.technicalserviceapi.user.model.User;

import java.util.UUID;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class TotpCredential {

    @Id
    private UUID id;

    private String secret;

    @OneToOne
    private User user;

    private Long lastUsedTimestamp;

    public TotpCredential(String secret, User user) {
        this.id = UUID.randomUUID();
        this.secret = secret;
        this.user = user;
    }

    public void updateLastUsedTimestamp(Long lastUsedTimestamp) {
        this.lastUsedTimestamp = lastUsedTimestamp;
    }

}