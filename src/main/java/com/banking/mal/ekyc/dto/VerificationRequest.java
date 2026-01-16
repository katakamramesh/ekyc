package com.banking.mal.ekyc.dto;

import lombok.Data;

@Data
public class VerificationRequest {

    private String customerId;

    // Document fields
    private String documentType;
    private String documentNumber;
    private String expiryDate;
    private String documentImageUrl;

    // Biometric fields
    private String selfieUrl;
    private String idPhotoUrl;

    // Address fields
    private String address;
    private String proofType;
    private String proofDate;
    private String proofUrl;

    // Sanctions fields
    private String fullName;
    private String dateOfBirth;
    private String nationality;

    // Getters, setters, constructor (or @Data if using Lombok)
}
