package com.banking.mal.ekyc.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CustomerDTO {
    private String customerID;
    private String fullName;
    private LocalDate dateOfBirth;
    private String email;
    private String phone;
    private String address;
}
