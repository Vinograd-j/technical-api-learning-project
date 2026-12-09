package net.vinograd.technicalserviceapi.exception;

import lombok.Getter;
import org.springframework.security.core.AuthenticationException;

@Getter
public class TotpRuinedException extends AuthenticationException {

    private final Reason reason;

    public TotpRuinedException(Reason reason) {
        super("Challenge is failed due to: " + reason.name());
        this.reason = reason;
    }

    public enum Reason {
        WRONG_CODE, ALREADY_USED
    }

}