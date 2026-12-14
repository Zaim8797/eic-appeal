package com.example.eic_appeal.repository;

import com.example.eic_appeal.entity.HighCourtAppeal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HighCourtAppealRepository
        extends JpaRepository<HighCourtAppeal, Integer> {
}