package net.vinograd.technicalserviceapi.user.controller;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.user.model.User;
import net.vinograd.technicalserviceapi.user.service.UserService;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/private")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;

    @PatchMapping("/newtech")
    public void giveTechnicianPerms(UUID id) {
        this.userService.changeRole(id, User.Role.TECHNICIAN);
    }

}