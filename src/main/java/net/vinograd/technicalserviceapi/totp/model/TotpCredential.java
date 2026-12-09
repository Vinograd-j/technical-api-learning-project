package net.vinograd.technicalserviceapi.totp.model;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.vinograd.technicalserviceapi.totp.encryption.model.EncryptedSecret;

import java.util.UUID;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TotpCredential {

    @Id
    @Getter
    private UUID userId;

    @Embedded
    private StoredEncryptedSecret encryptedSecret;

    @Getter
    private Long lastUsedTimeStep;

    public TotpCredential(StoredEncryptedSecret secret, UUID userId) {
        this.encryptedSecret = secret;
        this.userId = userId;
    }

    public void updateLastUsedTimestamp(Long lastUsedTimestamp) {
        this.lastUsedTimeStep = lastUsedTimestamp;
    }

    public EncryptedSecret getEncryptedSecret() {
        return encryptedSecret.encryptedSecret();
    }

}