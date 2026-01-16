package com.banking.mal.ekyc.dto;

public class VerificationResponse {

    private KYCDecision decision;

    public VerificationResponse(KYCDecision decision) {
        this.decision = decision;
    }

    public KYCDecision getDecision() {
        return decision;
    }

    public void setDecision(KYCDecision decision) {
        this.decision = decision;
    }
}
