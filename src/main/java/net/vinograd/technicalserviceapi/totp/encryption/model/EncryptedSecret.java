package net.vinograd.technicalserviceapi.totp.encryption.model;

public record EncryptedSecret(
        byte[] ciphertext,
        byte[] iv
) { }