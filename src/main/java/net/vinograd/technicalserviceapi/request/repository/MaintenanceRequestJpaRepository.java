package net.vinograd.technicalserviceapi.request.repository;

import net.vinograd.technicalserviceapi.request.model.MaintenanceRequest;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface MaintenanceRequestJpaRepository extends JpaRepository<@NonNull MaintenanceRequest, @NonNull UUID>,
                                                         JpaSpecificationExecutor<@NonNull MaintenanceRequest>
{ }