package com.example.cardIssuance.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class CardResponse {
    private Long id;
    private String cardholderName;
    private BigDecimal balance;
    private Instant createdAt;
}

