
package com.example.eic_appeal.service;

import com.example.eic_appeal.entity.Award;
import com.example.eic_appeal.projection.AwardCaseProjection;
import com.example.eic_appeal.repository.AwardRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AwardService {

    private final AwardRepository repo;

    public AwardService(AwardRepository repo) {
        this.repo = repo;
    }

    public List<Award> getAward() {
        return repo.findAll();
    }

    public Optional<AwardCaseProjection> getAwardWithCase(Integer awardIndex) {
        return repo.findAwardWithCase(awardIndex);
    }

    public Optional<AwardCaseProjection>getAwardByNumber(String awardNumber) {
        return repo.findAwardByNumber(awardNumber);
    }
}
