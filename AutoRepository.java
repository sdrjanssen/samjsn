package com.samjsn.samjsn.repository;

import com.samjsn.samjsn.model.Auto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutoRepository extends JpaRepository<Auto, Long> {
    Optional<Auto> findByKenteken(String kenteken);
    List<Auto> findByKlantId(Long klantId);
}