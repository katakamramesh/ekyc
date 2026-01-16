package com.banking.mal.ekyc.service;

import com.banking.mal.ekyc.dto.BiometricRequest;
import com.banking.mal.ekyc.dto.BiometricResponse;
import com.banking.mal.ekyc.dto.VerificationRequest;
import com.banking.mal.ekyc.dto.VerificationResult;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class BiometricService {

    private final HttpClientService httpClientService;

    public BiometricService(HttpClientService httpClientService) {
        this.httpClientService = httpClientService;
    }

    public VerificationResult verify(VerificationRequest request, String correlationId) {
        log.info(":correlationId :"  + correlationId, "customerID : " +request.getCustomerId());

        BiometricRequest bioRequest = new BiometricRequest(
                request.getCustomerId(),
                request.getSelfieUrl(),
                request.getIdPhotoUrl()
        );

        BiometricResponse response = httpClientService.post(
                "/api/v1/face-match",
                bioRequest,
                BiometricResponse.class,
                correlationId
        );

        return VerificationResult.fromBiometricResponse(response);
    }
}
