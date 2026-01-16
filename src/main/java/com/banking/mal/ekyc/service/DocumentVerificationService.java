package com.banking.mal.ekyc.service;

import com.banking.mal.ekyc.dto.DocumentVerificationRequest;
import com.banking.mal.ekyc.dto.DocumentVerificationResponse;
import com.banking.mal.ekyc.dto.VerificationRequest;
import com.banking.mal.ekyc.dto.VerificationResult;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class DocumentVerificationService {

    private final HttpClientService httpClientService;

    public DocumentVerificationService(HttpClientService httpClientService) {
        this.httpClientService = httpClientService;
    }

    public VerificationResult verify(VerificationRequest request, String correlationId) {
        log.info(":correlationId :"  + correlationId, "customerID : " +request.getCustomerId());
        DocumentVerificationRequest docRequest = new DocumentVerificationRequest(
                request.getCustomerId(),
                request.getDocumentType(),
                request.getDocumentNumber(),
                request.getExpiryDate(),
                request.getDocumentImageUrl()
        );

        DocumentVerificationResponse response = httpClientService.post(
                "/api/v1/verify-document",
                docRequest,
                DocumentVerificationResponse.class,
                correlationId
        );

        return VerificationResult.fromDocumentResponse(response);
    }
}
