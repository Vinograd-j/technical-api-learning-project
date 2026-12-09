package net.vinograd.technicalserviceapi.totp.encryption;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Configuration
public class EnctyprionConfiguration {

    @Bean
    public SecretKey totpEncryptionKey(@Value("${totp.secret.encryption.key}") String encodedKey) {
        byte[] decoded = Base64.getDecoder().decode(encodedKey);

        if (decoded.length != 32)
            throw new IllegalStateException("Invalid AES-265 key length");

        return new SecretKeySpec(decoded, "AES");
    }

}
