package com.samjsn.samjsn.repository;

import com.samjsn.samjsn.model.Tekortkoming;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TekortkomingRepository extends JpaRepository<Tekortkoming, Long> {
    List<Tekortkoming> findByKeuringId(Long keuringId);
}