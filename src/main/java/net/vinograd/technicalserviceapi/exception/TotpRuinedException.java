package net.vinograd.technicalserviceapi.exception;

import lombok.Getter;

@Getter
public class TotpRuinedException extends RuntimeException {

    private final Reason reason;

    public TotpRuinedException(Reason reason) {
        super("Challenge is failed due to: " + reason.name());
        this.reason = reason;
    }

    public enum Reason {
        WRONG_CODE, ALREADY_USED
    }

}