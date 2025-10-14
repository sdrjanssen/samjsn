package com.samjsn.samjsn.repository;

import com.samjsn.samjsn.model.Reparatie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReparatieRepository extends JpaRepository<Reparatie, Long> {
    List<Reparatie> findByAutoId(Long autoId);
    List<Reparatie> findByStatus(String status);
}