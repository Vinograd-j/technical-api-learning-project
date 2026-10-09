package net.vinograd.technicalserviceapi.request.api.exception;

import net.vinograd.technicalserviceapi.exception.EntityNotFoundException;
import net.vinograd.technicalserviceapi.exception.IllegalStateTransitionException;
import net.vinograd.technicalserviceapi.request.api.controller.MaintenanceRequestController;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.sql.Timestamp;

@ControllerAdvice(assignableTypes = { MaintenanceRequestController.class })
@NullMarked
public class WebApiExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    ResponseEntity<Error> handleNoSuchElementException(EntityNotFoundException ex) {
        return new ResponseEntity<>(new Error(ex.getMessage(), new Timestamp(System.currentTimeMillis())), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IllegalStateTransitionException.class)
    ResponseEntity<Error> handleIllegalStateTransitionException(IllegalStateTransitionException ex) {
        return new ResponseEntity<>(new Error(ex.getMessage(), new Timestamp(System.currentTimeMillis())), HttpStatus.BAD_REQUEST);
    }

    private static class Error {

        String message;

        Timestamp timestamp;

        public Error(String message, Timestamp timestamp) {
            this.message = message;
            this.timestamp = timestamp;
        }
    }

}