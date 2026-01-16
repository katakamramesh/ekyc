package com.banking.mal.ekyc.dto;

import lombok.Data;

@Data
public class AddressVerificationRequest {
    private String customerId;
    private String address;
    private String proofType;
    private String proofDate;
    private String proofUrl;

    public AddressVerificationRequest(String customerId, String address, String proofType,
                                      String proofDate, String proofUrl) {
        this.customerId = customerId;
        this.address = address;
        this.proofType = proofType;
        this.proofDate = proofDate;
        this.proofUrl = proofUrl;
    }
    // Getters/setters
}

