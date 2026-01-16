package com.banking.mal.ekyc.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class VerificationResult {

    private String serviceName;
    private String status; // PASS / FAIL / HIT / CLEAR
    private int confidence;
    private boolean documentExpired;
    private boolean sanctionsHit;

    // Optional fields
    private List<String> reasons;

    public VerificationResult(String serviceName, String status, int confidence) {
        this.serviceName = serviceName;
        this.status = status;
        this.confidence = confidence;
        this.documentExpired = false;
        this.sanctionsHit = false;
        this.reasons = new ArrayList<>();
    }

    // Static factory methods for mapping from service responses
    public static VerificationResult fromDocumentResponse(DocumentVerificationResponse resp) {
        VerificationResult result = new VerificationResult("DOCUMENT", resp.getStatus(), resp.getConfidence());
        if ("EXPIRED".equalsIgnoreCase(resp.getStatus())) {
            result.setDocumentExpired(true);
        }
        result.setReasons(resp.getReasons());
        return result;
    }

    public static VerificationResult fromBiometricResponse(BiometricResponse resp) {
        return new VerificationResult("BIOMETRIC", resp.getStatus(), resp.getConfidence());
    }

    public static VerificationResult fromAddressResponse(AddressVerificationResponse resp) {
        return new VerificationResult("ADDRESS", resp.getStatus(), resp.getConfidence());
    }

    public static VerificationResult fromSanctionsResponse(SanctionsResponse resp) {
        VerificationResult result = new VerificationResult("SANCTIONS", resp.getStatus(), 100);
        if ("HIT".equalsIgnoreCase(resp.getStatus())) {
            result.setSanctionsHit(true);
        }
        return result;
    }

    // Getters and setters
}
