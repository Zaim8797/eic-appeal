package com.example.eic_appeal.service;

import com.example.eic_appeal.entity.Case;
import com.example.eic_appeal.repository.CaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CaseService {

    @Autowired
    CaseRepository repo;

    public List<Case> getCase(){
        return repo.findAll();
    }

    public Case getCaseById(Integer caseIndex){
        return repo.findById(caseIndex).orElse(null);
    }

    public List<Case> getCaseByNumber(String caseNumber) {
        return repo.findByCaseNumberContaining(caseNumber);
    }

}
