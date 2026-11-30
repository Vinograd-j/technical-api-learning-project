package net.vinograd.technicalserviceapi.user.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreatedDTO {

    private String login;

    private UUID id;

}