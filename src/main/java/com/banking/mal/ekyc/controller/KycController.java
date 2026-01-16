package com.banking.mal.ekyc.controller;

import com.banking.mal.ekyc.dto.KYCDecision;
import com.banking.mal.ekyc.dto.VerificationRequest;
import com.banking.mal.ekyc.dto.VerificationResponse;
import com.banking.mal.ekyc.dto.VerificationResult;
import com.banking.mal.ekyc.service.*;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/kyc")
@Log4j2
public class KycController {

    private final DocumentVerificationService documentService;
    private final BiometricService biometricService;
    private final AddressVerificationService addressService;
    private final SanctionsScreeningService sanctionsService;
    private final DecisionEngine decisionEngine;

    public KycController(DocumentVerificationService documentService,
                         BiometricService biometricService,
                         AddressVerificationService addressService,
                         SanctionsScreeningService sanctionsService,
                         DecisionEngine decisionEngine) {
        this.documentService = documentService;
        this.biometricService = biometricService;
        this.addressService = addressService;
        this.sanctionsService = sanctionsService;
        this.decisionEngine = decisionEngine;
    }

    @PostMapping("/verify")
    public ResponseEntity<VerificationResponse> verify(@RequestBody VerificationRequest request) {
        String correlationId = UUID.randomUUID().toString();
        log.info("KYC request received for customer {} [correlationId={}]", request.getCustomerId(), correlationId);

        List<VerificationResult> results = new ArrayList<>();
        results.add(documentService.verify(request, correlationId));
        results.add(biometricService.verify(request, correlationId));
        results.add(addressService.verify(request, correlationId));
        results.add(sanctionsService.verify(request, correlationId));

        KYCDecision decision = decisionEngine.decide(results);
        log.info("KYC decision for customer {}: {} [correlationId={}]", request.getCustomerId(), decision, correlationId);

        return ResponseEntity.ok(new VerificationResponse(decision));
    }
}

