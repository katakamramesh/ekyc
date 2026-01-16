package com.banking.mal.ekyc.dto;

import lombok.Data;

@Data
public class SanctionsRequest {
    private String customerId;
    private String fullName;
    private String dateOfBirth;
    private String nationality;

    public SanctionsRequest(String customerId, String fullName, String dateOfBirth, String nationality) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
    }
    // Getters/setters
}

