package net.vinograd.technicalserviceapi.security.totp.service;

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

    public String generateCode(String secret, Instant time) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA1");

        SecretKeySpec key = new SecretKeySpec(secret.getBytes(), "HmacSHA1");
        mac.init(key);
        long epochSecond = time.getEpochSecond();
        long numberOfInterval = epochSecond / 30;

        byte[] array = ByteBuffer.allocate(Long.BYTES).putLong(numberOfInterval).array();
        byte[] bytes = mac.doFinal(array);

        int offset = bytes[bytes.length - 1] & 0x0F;
        byte[] code = Arrays.copyOfRange(bytes, offset, offset + 3);

        int binary = (code[0] & 0x7F << 24) |
                     (code[0] & 0xFF << 16) |
                     (code[1] & 0xFF << 8)  |
                     (code[2] & 0xFF);

        int otp = binary % 1_000_000;
        return String.format(Locale.ROOT, "%06d", otp);
    }

    public OptionalLong verify(String secret, String code, Instant time) throws NoSuchAlgorithmException, InvalidKeyException {
        String T1 = generateCode(secret, time.minusSeconds(30));
        String T2 = generateCode(secret, time);
        String T3 = generateCode(secret, time.plusSeconds(30));

        return T1.equals(code) ? OptionalLong.of(time.minusSeconds(30).getEpochSecond()) :
               T2.equals(code) ? OptionalLong.of(time.getEpochSecond()) :
               T3.equals(code) ? OptionalLong.of(time.plusSeconds(30).getEpochSecond()) :
               OptionalLong.empty();
    }

    public String generateOtpAuthUri(String username, String secret) {
        return "otpauth://totp/TechnicalService:" + username + "?secret=" + secret + "&issuer=TechnicalService&algorithm=SHA1&digits=6&period=30";
    }

}