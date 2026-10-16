package net.vinograd.technicalserviceapi.request.api.exception;

import jakarta.persistence.OptimisticLockException;
import net.vinograd.technicalserviceapi.exception.EntityNotFoundException;
import net.vinograd.technicalserviceapi.exception.IllegalStateTransitionException;
import net.vinograd.technicalserviceapi.request.api.controller.MaintenanceRequestController;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@ControllerAdvice(assignableTypes = { MaintenanceRequestController.class })
@NullMarked
public class WebApiExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    ResponseEntity<Error> handleNoSuchElementException(EntityNotFoundException ex) {
        Error error = new Error(
                "requested entity not found: " +
                        ex.getClazz().getSimpleName() + " " +
                        ex.getId(),
                Instant.now(),
                Map.of()
        );

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IllegalStateTransitionException.class)
    ResponseEntity<Error> handleIllegalStateTransitionException(IllegalStateTransitionException ex) {
        Error error = new Error(
                "State transition couldn't be found",
                Instant.now(),
                Map.of(ex.getMessage(), ex.getSecondState())
        );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<Error> handleValidationException(MethodArgumentNotValidException ex) {
        Error error = new Error(
                "State transition couldn't be found",
                Instant.now(),
                ex.getFieldErrors().stream()
                        .collect(Collectors.toMap
                                    (
                                        FieldError::getField,
                                            err -> Objects.requireNonNullElse(
                                                    err.getDefaultMessage(),
                                                    "Invalid value"),
                                        (a, b) -> a
                                    )
                                )
        );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(OptimisticLockException.class)
    ResponseEntity<Error> handleOptimisticLockException() {
        Error error = new Error(
                "Optimistic lock! Conflict",
                Instant.now(),
                Map.of()
        );

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

}