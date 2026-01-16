package com.banking.mal.ekyc.service;

import com.banking.mal.ekyc.dto.VerificationRequest;
import com.banking.mal.ekyc.dto.VerificationResult;
import org.springframework.stereotype.Component;

@Component
public class DocumentVerificationClient implements VerificationClient {

    private final HttpClientService httpClientService;

    public DocumentVerificationClient(HttpClientService httpClientService) {
        this.httpClientService = httpClientService;
    }

    @Override
    public VerificationResult verify(VerificationRequest request, String correlationId) {
        return httpClientService.post(
                "/api/v1/verify-document",
                request,
                VerificationResult.class,
                correlationId
        );
    }
}
