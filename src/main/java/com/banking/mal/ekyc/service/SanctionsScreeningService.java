package com.banking.mal.ekyc.service;

import com.banking.mal.ekyc.dto.SanctionsRequest;
import com.banking.mal.ekyc.dto.SanctionsResponse;
import com.banking.mal.ekyc.dto.VerificationRequest;
import com.banking.mal.ekyc.dto.VerificationResult;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class SanctionsScreeningService {

    private final HttpClientService httpClientService;

    public SanctionsScreeningService(HttpClientService httpClientService) {
        this.httpClientService = httpClientService;
    }

    public VerificationResult verify(VerificationRequest request, String correlationId) {
        log.info(":correlationId :"  + correlationId, "customerID : " +request.getCustomerId());

        SanctionsRequest sanctionsRequest = new SanctionsRequest(
                request.getCustomerId(),
                request.getFullName(),
                request.getDateOfBirth(),
                request.getNationality()
        );

        SanctionsResponse response = httpClientService.post(
                "/api/v1/check-sanctions",
                sanctionsRequest,
                SanctionsResponse.class,
                correlationId
        );

        return VerificationResult.fromSanctionsResponse(response);
    }
}
