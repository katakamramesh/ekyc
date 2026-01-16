package com.banking.mal.ekyc.dto;

import lombok.Data;

@Data
public class BiometricResponse {
    private String status;
    private int confidence;
    private double similarityScore;

    // Getters/setters
}