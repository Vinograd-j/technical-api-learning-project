package net.vinograd.technicalserviceapi.user.mapper;

import net.vinograd.technicalserviceapi.user.dto.*;
import net.vinograd.technicalserviceapi.user.model.User;

public class ModelDTOMapper {

    public static CreatedDTO mapToCreatedDTO(User user) {
        return new CreatedDTO(
                user.getLogin(),
                user.getId()
        );
    }

    public static UserDTO mapToDTO(User user) {
        return new UserDTO(
                user.getLogin(),
                user.getId()
        );
    }
}