package com.banking.mal.ekyc.dto;

import lombok.Data;

import java.util.List;

@Data
public class AddressVerificationResponse {
    private String status;
    private int confidence;
    private List<String> reasons;

    // Getters/setters
}
