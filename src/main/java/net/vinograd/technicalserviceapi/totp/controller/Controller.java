package net.vinograd.technicalserviceapi.totp.controller;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.security.JpaUserDetails;
import net.vinograd.technicalserviceapi.totp.dto.TotpDisableRequest;
import net.vinograd.technicalserviceapi.totp.service.TotpCredentialService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/totp")
@RequiredArgsConstructor
public class Controller {

    private final TotpCredentialService credentialService;

    @PostMapping("/enable")
    String enableTotp(@AuthenticationPrincipal JpaUserDetails userDetails) {
        UUID userId = userDetails.getUserId();

        return credentialService.enableTotp(userId);
    }

    @DeleteMapping("/disable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void disableTotp(Authentication authentication, @RequestBody TotpDisableRequest request) {
        UUID userId = UUID.fromString(authentication.getName());

        credentialService.disableTotp(userId, request.getCode());
    }

}