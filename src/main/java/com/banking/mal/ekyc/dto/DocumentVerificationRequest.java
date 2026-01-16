package com.banking.mal.ekyc.dto;

import java.util.List;

public class DocumentVerificationRequest {
    private String customerId;
    private String documentType;
    private String documentNumber;
    private String expiryDate;
    private String documentImageUrl;

    public DocumentVerificationRequest(String customerId, String documentType, String documentNumber,
                                       String expiryDate, String documentImageUrl) {
        this.customerId = customerId;
        this.documentType = documentType;
        this.documentNumber = documentNumber;
        this.expiryDate = expiryDate;
        this.documentImageUrl = documentImageUrl;
    }
    // Getters/setters
}

