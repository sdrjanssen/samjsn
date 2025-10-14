package com.samjsn.samjsn.repository;

import com.samjsn.samjsn.model.Gebruiker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GebruikerRepository extends JpaRepository<Gebruiker, Long> {
    Optional<Gebruiker> findByGebruikersnaam(String gebruikersnaam);
    Boolean existsByGebruikersnaam(String gebruikersnaam);
    Boolean existsByEmail(String email);
}
