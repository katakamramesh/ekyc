package com.banking.mal.ekyc.dto;

import lombok.Data;

@Data
public class BiometricRequest {
    private String customerId;
    private String selfieUrl;
    private String idPhotoUrl;

    public BiometricRequest(String customerId, String selfieUrl, String idPhotoUrl) {
        this.customerId = customerId;
        this.selfieUrl = selfieUrl;
        this.idPhotoUrl = idPhotoUrl;
    }
    // Getters/setters
}

