package net.vinograd.technicalserviceapi.request.converter;

import net.vinograd.technicalserviceapi.request.dto.general.MaintenanceRequestId;
import org.jspecify.annotations.NonNull;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class RequestIdConverter implements Converter<@NonNull String, MaintenanceRequestId> {

    @Override
    public MaintenanceRequestId convert(String source) {
        UUID uuid = UUID.fromString(source);
        return new MaintenanceRequestId(uuid);
    }

}