package net.vinograd.technicalserviceapi.totp.repository;

import net.vinograd.technicalserviceapi.totp.model.TotpCredential;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

@NullMarked
public interface TotpRepository extends JpaRepository<TotpCredential, UUID> {

}