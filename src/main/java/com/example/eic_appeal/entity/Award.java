package com.example.eic_appeal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cmgt_award")
public class Award {

    @Id
    @Column(name = "award_index")
    private Integer awardIndex;

    @Column(name ="case_index")
    private Integer caseIndex;

    @Column(name = "award_number")
    private String awardNumber;

    public Award(){

    }

    public Award(Integer awardIndex) {
        this.awardIndex = awardIndex;
    }

    //getter
    public Integer getAwardIndex() {
        return awardIndex;
    }

    public Integer getCaseIndex() {
        return caseIndex;
    }

    public String getAwardNumber() {
        return awardNumber;
    }

    //setter
    public void setAwardIndex(Integer awardIndex) {
        this.awardIndex = awardIndex;
    }

    public void setCaseIndex(Integer caseIndex) {
        this.caseIndex = caseIndex;
    }

    public void setAwardNumber(String awardNumber) {
        this.awardNumber = awardNumber;
    }

}
