package net.vinograd.technicalserviceapi.security.totp.repository;

import net.vinograd.technicalserviceapi.security.totp.model.TotpCredential;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

@NullMarked
public interface TotpRepository extends JpaRepository<TotpCredential, UUID> {

    Optional<TotpCredential> findByUser_Id(UUID userId);

}