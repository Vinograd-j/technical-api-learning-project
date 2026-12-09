package net.vinograd.technicalserviceapi.totp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.vinograd.technicalserviceapi.totp.encryption.model.EncryptedSecret;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StoredEncryptedSecret {

    @Column(nullable = false, length = 12, name = "encryption_iv")
    private byte[] iv;

    @Column(nullable = false, name = "encrypted_secret")
    private byte[] ciphertext;

    public StoredEncryptedSecret(EncryptedSecret secret) {
        this.iv = secret.iv().clone();
        this.ciphertext = secret.ciphertext().clone();
    }

    public EncryptedSecret encryptedSecret() {
        return new EncryptedSecret(this.iv, this.ciphertext);
    }

}