package net.vinograd.technicalserviceapi.totp.encryption.algorithm;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.totp.encryption.model.EncryptedSecret;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AesGcmTotpSecretEncryptor implements TotpSecretEncryptor {

    private final SecretKey key;

    private final SecureRandom random = new SecureRandom();

    @Override
    public EncryptedSecret encrypt(String secret, UUID userId) {
        byte[] iv = new byte[12];
        random.nextBytes(iv);

        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

            cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(128, iv));
            cipher.updateAAD(createAad(userId));

            byte[] ciphertext = cipher.doFinal(secret.getBytes(StandardCharsets.UTF_8));

            return new EncryptedSecret(ciphertext, iv);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String decrypt(EncryptedSecret secret, UUID userId) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

            cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(128, secret.iv()));
            cipher.updateAAD(createAad(userId));

            byte[] plainTest = cipher.doFinal(secret.ciphertext());
            return new String(plainTest, StandardCharsets.UTF_8);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(e);
        }

    }

    private byte[] createAad(UUID userId) {
        return ByteBuffer.allocate(16)
                .putLong(userId.getMostSignificantBits())
                .putLong(userId.getLeastSignificantBits())
                .array();
    }

}
