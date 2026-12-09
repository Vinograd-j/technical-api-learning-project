package net.vinograd.technicalserviceapi.totp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class TotpDisableRequest {

    String code;

}
