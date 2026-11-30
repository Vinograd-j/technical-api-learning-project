package net.vinograd.technicalserviceapi.user.controller;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.user.dto.CreatedDTO;
import net.vinograd.technicalserviceapi.user.dto.UserCreationDTO;
import net.vinograd.technicalserviceapi.user.dto.UserDTO;
import net.vinograd.technicalserviceapi.user.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
public class UserController {

    private final UserService service;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    CreatedDTO createNew(@RequestBody UserCreationDTO dto) {
        System.out.println("123");
        return service.createNewUser(
                dto.getLogin(),
                dto.getPassword()
        );
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    UserDTO findById(@PathVariable UUID id) {
        return service.findById(id);
    }

}