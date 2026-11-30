package net.vinograd.technicalserviceapi.security.totp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class CredentialCreatedDto {

    private final String secret;

    private final UUID userId;

}