package net.vinograd.technicalserviceapi.user.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserCreationDTO {

    private String login;

    private String password;
}