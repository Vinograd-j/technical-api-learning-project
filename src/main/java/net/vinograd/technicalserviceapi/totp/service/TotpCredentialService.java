package net.vinograd.technicalserviceapi.totp.service;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.exception.EntityNotFoundException;
import net.vinograd.technicalserviceapi.exception.TotpManagementDenied;
import net.vinograd.technicalserviceapi.exception.TotpRuinedException;
import net.vinograd.technicalserviceapi.totp.encryption.algorithm.AesGcmTotpSecretEncryptor;
import net.vinograd.technicalserviceapi.totp.encryption.model.EncryptedSecret;
import net.vinograd.technicalserviceapi.totp.model.StoredEncryptedSecret;
import net.vinograd.technicalserviceapi.totp.model.TotpCredential;
import net.vinograd.technicalserviceapi.totp.repository.TotpRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.OptionalLong;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TotpCredentialService {

    private final TotpRepository repository;

    private final TotpService totpService;

    private final AesGcmTotpSecretEncryptor encryptor;

    @Transactional
    public boolean verify(UUID userId, String code) {
        TotpCredential credential = this.repository.findById(userId).orElseThrow(() -> new EntityNotFoundException(TotpCredential.class, userId));

        String decryptedSecret = encryptor.decrypt(credential.getEncryptedSecret(), userId);

        try {
            OptionalLong verify = this.totpService.verify(decryptedSecret, code, Instant.now());
            if (verify.isEmpty())
                return false;

            Long lastUsedTimestamp = credential.getLastUsedTimeStep();
            long step = verify.getAsLong();

            if (lastUsedTimestamp != null && step <= lastUsedTimestamp)
                return false;

            credential.updateLastUsedTimestamp(step);

            return true;
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException(e);
        }
    }

    @Transactional
    public void disableTotp(UUID userId, String code) {
        if (!isEnabled(userId))
            throw new TotpManagementDenied("Totp is not enabled for user: ", userId);

        if (!verify(userId, code))
            throw new TotpRuinedException(TotpRuinedException.Reason.WRONG_CODE);

        this.repository.deleteById(userId);
    }

    @Transactional
    public String enableTotp(UUID userId) {
        if (isEnabled(userId))
            throw new TotpManagementDenied("Totp is already enabled for user: ", userId);

        String secret = totpService.generateSecret();

        EncryptedSecret encryptedSecret = encryptor.encrypt(secret, userId);

        TotpCredential credential = new TotpCredential(new StoredEncryptedSecret(encryptedSecret), userId);

        repository.save(credential);

        return totpService.generateOtpAuthUri(secret);
    }

    @Transactional(readOnly = true)
    public boolean isEnabled(UUID userId) {
        return repository.existsById(userId);
    }
}