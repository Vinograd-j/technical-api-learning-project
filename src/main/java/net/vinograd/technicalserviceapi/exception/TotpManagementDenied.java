package net.vinograd.technicalserviceapi.exception;

import lombok.Getter;

import java.util.UUID;

@Getter
public class TotpManagementDenied extends RuntimeException {

    private final UUID userId;

    public TotpManagementDenied(String message, UUID userId) {
        super(message);
        this.userId = userId;
    }

}
