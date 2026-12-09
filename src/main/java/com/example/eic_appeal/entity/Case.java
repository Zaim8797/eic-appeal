package com.example.eic_appeal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cmgt_case_registration")
public class Case {

    @Id
    @Column(name = "case_index")
    private Integer caseIndex;

    @Column(name = "case_number")
    private String caseNumber;

    @Column(name = "first_party")
    private String firstParty;

    @Column(name = "opp_party")
    private String oppParty;

    // Getter and Setter

    public Integer getCaseIndex() {
        return caseIndex;
    }

    public void setCaseIndex(Integer caseIndex) {
        this.caseIndex = caseIndex;
    }

    public String getCaseNumber() {
        return caseNumber;
    }

    public void setCaseNumber(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    public String getFirstParty() {
        return firstParty;
    }

    public void setFirstParty(String firstParty) {
        this.firstParty = firstParty;
    }

    public String getOppParty() {
        return oppParty;
    }

    public void setOppParty(String oppParty) {
        this.oppParty = oppParty;
    }
}
