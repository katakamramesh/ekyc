package com.banking.mal.ekyc.service;

import com.banking.mal.ekyc.dto.AddressVerificationRequest;
import com.banking.mal.ekyc.dto.AddressVerificationResponse;
import com.banking.mal.ekyc.dto.VerificationRequest;
import com.banking.mal.ekyc.dto.VerificationResult;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class AddressVerificationService {

    private final HttpClientService httpClientService;

    public AddressVerificationService(HttpClientService httpClientService) {
        this.httpClientService = httpClientService;
    }

    public VerificationResult verify(VerificationRequest request, String correlationId) {
        log.info(":correlationId :"  + correlationId, "customerID : " +request.getCustomerId());

        AddressVerificationRequest addrRequest = new AddressVerificationRequest(
                request.getCustomerId(),
                request.getAddress(),
                request.getProofType(),
                request.getProofDate(),
                request.getProofUrl()
        );

        AddressVerificationResponse response = httpClientService.post(
                "/api/v1/verify-address",
                addrRequest,
                AddressVerificationResponse.class,
                correlationId
        );

        return VerificationResult.fromAddressResponse(response);
    }
}
