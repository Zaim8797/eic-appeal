package com.example.eic_appeal.controller;

import com.example.eic_appeal.entity.Case;
import com.example.eic_appeal.service.CaseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CaseController {

    private final CaseService service;

    public CaseController(CaseService service) {
        this.service = service;
    }

    @GetMapping("/cases")
    public List<Case> Case() {
        return service.getCase();
    }

    @GetMapping("/case-index/{caseIndex}")
    public Case getCaseById(@PathVariable Integer caseIndex) {
        return service.getCaseById(caseIndex);
    }

    @GetMapping("/case-number/{caseNumber}")
    public List<Case> getCaseByNumber(@PathVariable String caseNumber) {
        return service.getCaseByNumber(caseNumber);
    }
}
