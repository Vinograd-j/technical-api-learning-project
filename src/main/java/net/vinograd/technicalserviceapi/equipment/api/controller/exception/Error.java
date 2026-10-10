package net.vinograd.technicalserviceapi.equipment.api.controller.exception;

import java.time.Instant;
public record Error(
        String message,
        Instant timestamp
) { }
