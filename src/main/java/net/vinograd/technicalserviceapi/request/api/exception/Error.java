package net.vinograd.technicalserviceapi.request.api.exception;

import java.time.Instant;
import java.util.Map;

public record Error(
        String message,
        Instant timestamp,
        Map<String, String> fieldErrors
) { }
