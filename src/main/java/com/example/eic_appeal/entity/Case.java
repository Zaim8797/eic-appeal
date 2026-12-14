package com.example.eic_appeal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cmgt_case_registration")
public class Case {

    @Id
    @Column(name = "case_index")
    private Integer caseIndex;

    @Column(name = "case_no_full")
    private String caseNumber;

    @Column(name = "first_party")
    private String firstParty;

    @Column(name = "opp_party")
    private String oppParty;

    // Required by JPA
    public Case() {
    }

    // Used for your mock data in CaseService
    public Case(Integer caseIndex, String caseNumber) {
        this.caseIndex = caseIndex;
        this.caseNumber = caseNumber;
    }

    //getter
    public Integer getCaseIndex() {
        return caseIndex;
    }

    public String getCaseNumber() {
        return caseNumber;
    }

    public String getFirstParty() {
        return firstParty;
    }

    public String getOppParty() {
        return oppParty;
    }

    //setter
    public void setCaseIndex(Integer caseIndex) {
        this.caseIndex = caseIndex;
    }

    public void setCaseNumber(String caseNumber) {
        this.caseNumber = caseNumber;
    }

}
