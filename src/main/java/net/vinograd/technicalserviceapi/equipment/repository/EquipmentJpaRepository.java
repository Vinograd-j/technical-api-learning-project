package net.vinograd.technicalserviceapi.equipment.repository;

import net.vinograd.technicalserviceapi.equipment.model.Equipment;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EquipmentJpaRepository extends JpaRepository<@NonNull Equipment, @NonNull UUID> {

}