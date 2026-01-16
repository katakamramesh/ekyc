package com.banking.mal.ekyc.service;

import com.banking.mal.ekyc.dto.KYCDecision;
import com.banking.mal.ekyc.dto.VerificationResult;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DecisionEngine {

    private static final int FACE_MATCH_THRESHOLD = 80;

    public KYCDecision decide(List<VerificationResult> results) {

        for (VerificationResult result : results) {
            if (result.isSanctionsHit()) {
                return KYCDecision.REJECTED;
            }

            if (result.isDocumentExpired()) {
                return KYCDecision.REJECTED;
            }
        }

        for (VerificationResult result : results) {
            if (FACE_MATCH_THRESHOLD > result.getConfidence()) {
                return KYCDecision.MANUAL_REVIEW;
            }
        }

        return KYCDecision.APPROVED;
    }
}
