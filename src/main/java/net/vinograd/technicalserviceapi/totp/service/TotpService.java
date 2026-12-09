package net.vinograd.technicalserviceapi.totp.service;

import org.apache.commons.codec.binary.Base32;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalLong;

@Service
public class TotpService {

    public String generateSecret() {
        SecureRandom random = new SecureRandom();

        byte[] secret = new byte[20];
        random.nextBytes(secret);

        return Base32.builder().get().encodeToString(secret);
    }

    private String generateCode(String secret, Instant time) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA1");

        byte[] decodedSecret = Base32.builder().get().decode(secret);

        SecretKeySpec key = new SecretKeySpec(
                decodedSecret, "HmacSHA1"
        );

        mac.init(key);
        long epochSecond = time.getEpochSecond();
        long numberOfInterval = epochSecond / 30;

        byte[] array = ByteBuffer.allocate(Long.BYTES).putLong(numberOfInterval).array();
        byte[] bytes = mac.doFinal(array);

        int offset = bytes[bytes.length - 1] & 0x0F;
        byte[] code = Arrays.copyOfRange(bytes, offset, offset + 4);

        int binary = ((code[0] & 0x7F) << 24) |
                     ((code[1] & 0xFF) << 16) |
                     ((code[2] & 0xFF) << 8)  |
                     (code[3] & 0xFF);

        int otp = binary % 1_000_000;
        return String.format(Locale.ROOT, "%06d", otp);
    }

    public OptionalLong verify(String secret, String code, Instant time) throws NoSuchAlgorithmException, InvalidKeyException {
        long currentStep = time.getEpochSecond() / 30;

        for (long step = currentStep - 1; step <= currentStep + 1; step++) {
            Instant stepTime = Instant.ofEpochSecond(step * 30);

            if (generateCode(secret, stepTime).equals(code))
                return OptionalLong.of(step);
        }

        return OptionalLong.empty();
    }

    public String generateOtpAuthUri(String secret) {
        return "otpauth://totp/TechnicalService:" + " " + "?secret=" + secret + "&issuer=TechnicalService&algorithm=SHA1&digits=6&period=30";
    }

}