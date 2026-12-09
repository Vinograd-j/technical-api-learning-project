package net.vinograd.technicalserviceapi.totp.encryption.algorithm;

import net.vinograd.technicalserviceapi.totp.encryption.model.EncryptedSecret;

import java.util.UUID;

public interface TotpSecretEncryptor {

    EncryptedSecret encrypt(String secret, UUID userId);

    String decrypt(EncryptedSecret secret, UUID userId);

}
