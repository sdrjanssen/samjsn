package com.samjsn.samjsn.repository;

import com.samjsn.samjsn.model.Keuring;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KeuringRepository extends JpaRepository<Keuring, Long> {
    List<Keuring> findByAutoId(Long autoId);
}