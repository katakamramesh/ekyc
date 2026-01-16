package com.banking.mal.ekyc.dto;

import lombok.Data;

import java.util.List;

@Data
public class SanctionsResponse {
    private String status; // CLEAR or HIT
    private int matchCount;
    private List<String> matches;

    // Getters/setters
}