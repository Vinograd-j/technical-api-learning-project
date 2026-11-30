package net.vinograd.technicalserviceapi.security.totp.service;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.exception.EntityNotFoundException;
import net.vinograd.technicalserviceapi.exception.TotpRuinedException;
import net.vinograd.technicalserviceapi.security.totp.dto.CredentialCreatedDto;
import net.vinograd.technicalserviceapi.security.totp.model.TotpCredential;
import net.vinograd.technicalserviceapi.security.totp.repository.TotpRepository;
import net.vinograd.technicalserviceapi.user.model.User;
import org.springframework.stereotype.Service;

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

    public CredentialCreatedDto enableTotp(User user) {
        TotpCredential credential = new TotpCredential(totpService.generateSecret(), user);

        repository.save(credential);

        return new CredentialCreatedDto(credential.getSecret(), user.getId());
    }

    public boolean verify(UUID userId, String code) {
        TotpCredential credential = this.repository.findByUser_Id(userId).orElseThrow(() -> new EntityNotFoundException(TotpCredential.class, userId));

        try {
            OptionalLong verify = this.totpService.verify(credential.getSecret(), code, Instant.now());
            if (verify.isEmpty())
                throw new TotpRuinedException(TotpRuinedException.Reason.WRONG_CODE);

            Long lastUsedTimestamp = credential.getLastUsedTimestamp();
            long step = verify.getAsLong();

            if (lastUsedTimestamp != null && step < lastUsedTimestamp)
                return false;

            credential.updateLastUsedTimestamp(step);

            return true;
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException(e);
        }
    }

}