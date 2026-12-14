
package com.example.eic_appeal.service;

import com.example.eic_appeal.entity.TempHighCourtAppeal;
import com.example.eic_appeal.entity.HighCourtAppeal;
import com.example.eic_appeal.repository.TempHighCourtAppealRepository;
import com.example.eic_appeal.repository.HighCourtAppealRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TempHighCourtAppealService {

    private final TempHighCourtAppealRepository tempRepository;
    private final HighCourtAppealRepository officialRepository;

    public TempHighCourtAppealService(
            TempHighCourtAppealRepository tempRepository,
            HighCourtAppealRepository officialRepository) {
        this.tempRepository = tempRepository;
        this.officialRepository = officialRepository;
    }

    public TempHighCourtAppeal receiveAppeal(
            TempHighCourtAppeal appeal) {

        appeal.setStatus("PENDING");
        return tempRepository.save(appeal);
    }

    public List<TempHighCourtAppeal> getAllAppeals() {
        return tempRepository.findAll();
    }

    @Transactional
    public HighCourtAppeal approveAppeal(Integer id) {

        TempHighCourtAppeal tempAppeal = tempRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Appeal not found"));

        if (!"PENDING".equals(tempAppeal.getStatus())) {
            throw new IllegalStateException(
                    "Only PENDING appeals can be approved");
        }

        HighCourtAppeal officialAppeal = new HighCourtAppeal();

        officialAppeal.setEicAwardNumber(
                tempAppeal.getEicAwardNumber());

        officialAppeal.setEicCaseNumber(
                tempAppeal.getEicCaseNumber());

        officialAppeal.setHighCourtCaseNumber(
                tempAppeal.getHighCourtCaseNumber());

        officialAppeal.setEhcAppealId(
                tempAppeal.getEhcAppealId());

        HighCourtAppeal savedAppeal =
                officialRepository.save(officialAppeal);

        tempAppeal.setStatus("APPROVED");
        tempRepository.save(tempAppeal);

        return savedAppeal;
    }


    public TempHighCourtAppeal rejectAppeal(Integer id) {

        TempHighCourtAppeal tempAppeal =
                tempRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Appeal not found"));

        if (!"PENDING".equals(tempAppeal.getStatus())) {
            throw new IllegalStateException(
                    "Only PENDING appeals can be rejected");
        }

        tempAppeal.setStatus("REJECTED");

        return tempRepository.save(tempAppeal);
    }

}
