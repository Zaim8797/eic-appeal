package com.example.eic_appeal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ray_hc_appeal")
public class HighCourtAppeal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String eicAwardNumber;
    private String eicCaseNumber;
    private String highCourtCaseNumber;
    private String ehcAppealId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEicAwardNumber() {
        return eicAwardNumber;
    }

    public void setEicAwardNumber(String eicAwardNumber) {
        this.eicAwardNumber = eicAwardNumber;
    }

    public String getEicCaseNumber() {
        return eicCaseNumber;
    }

    public void setEicCaseNumber(String eicCaseNumber) {
        this.eicCaseNumber = eicCaseNumber;
    }

    public String getHighCourtCaseNumber() {
        return highCourtCaseNumber;
    }

    public void setHighCourtCaseNumber(String highCourtCaseNumber) {
        this.highCourtCaseNumber = highCourtCaseNumber;
    }

    public String getEhcAppealId() {
        return ehcAppealId;
    }

    public void setEhcAppealId(String ehcAppealId) {
        this.ehcAppealId = ehcAppealId;
    }
}
