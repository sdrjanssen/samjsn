package com.samjsn.samjsn.repository;

import com.samjsn.samjsn.model.Reparatiehandeling;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReparatiehandelingRepository extends JpaRepository<Reparatiehandeling, Long> {
    List<Reparatiehandeling> findByReparatieId(Long reparatieId);
}