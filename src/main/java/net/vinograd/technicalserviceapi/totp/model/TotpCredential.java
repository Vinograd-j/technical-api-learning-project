package net.vinograd.technicalserviceapi.totp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class TotpCredential {

    @Id
    private UUID userId;

    private String secret;

    private Long lastUsedTimeStep;

    public TotpCredential(String secret, UUID userId) {
        this.secret = secret;
        this.userId = userId;
    }

    public void updateLastUsedTimestamp(Long lastUsedTimestamp) {
        this.lastUsedTimeStep = lastUsedTimestamp;
    }

}