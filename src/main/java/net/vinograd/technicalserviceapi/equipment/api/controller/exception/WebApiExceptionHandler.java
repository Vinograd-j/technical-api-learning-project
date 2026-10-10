package net.vinograd.technicalserviceapi.equipment.api.controller.exception;

import net.vinograd.technicalserviceapi.equipment.api.controller.EquipmentController;
import net.vinograd.technicalserviceapi.exception.EntityNotFoundException;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice(assignableTypes = EquipmentController.class)
@NullMarked
public class WebApiExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    ResponseEntity<Error> handleException(EntityNotFoundException ex) {
        return new ResponseEntity<>(
                new Error("Requested entity not found: " + ex.getClazz() + " " + ex.getId()
                        , Instant.now()),
                HttpStatus.NOT_FOUND
        );
    }

}