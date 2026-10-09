package net.vinograd.technicalserviceapi.request.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.vinograd.technicalserviceapi.equipment.Equipment;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@NoArgsConstructor(access =  AccessLevel.PROTECTED)
@Getter
public class MaintenanceRequest {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Equipment equipment;

    private BigDecimal estimatedCost;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Instant createdAt;

    @Version
    private Long version;

    private UUID lastUpdatedBy;

    public MaintenanceRequest(Equipment equipment, BigDecimal estimatedCost, Instant createdAt) {
        this.id = UUID.randomUUID();
        this.equipment = equipment;
        this.estimatedCost = estimatedCost;
        this.status = Status.OPEN;
        this.createdAt = createdAt;
    }

    public void updateStatus(Status newStatus, UUID updatedBy) {
        this.status = newStatus;
        this.lastUpdatedBy = updatedBy;
    }

    public enum Status {
        OPEN, APPROVED, IN_PROCESS, DONE, REJECTED
    }

}