package com.example.eic_appeal.repository;

import com.example.eic_appeal.entity.Case;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CaseRepository extends JpaRepository<Case, Integer> {
    List<Case> findByCaseNumberContaining(String caseNumber);
}

