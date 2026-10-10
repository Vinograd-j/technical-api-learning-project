package net.vinograd.technicalserviceapi.equipment.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Getter
public class Equipment {

    @Id
    UUID id;

    String inventoryNumber;

    String name;

    public Equipment(String inventoryNumber, String name) {
        this.id = UUID.randomUUID();
        this.inventoryNumber = inventoryNumber;
        this.name = name;
    }

}