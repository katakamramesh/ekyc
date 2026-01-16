package com.banking.mal.ekyc.service;

import com.banking.mal.ekyc.dto.VerificationRequest;
import com.banking.mal.ekyc.dto.VerificationResult;

public interface VerificationClient {
    VerificationResult verify(VerificationRequest request,String correlationId);
}
