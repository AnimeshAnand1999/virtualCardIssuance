package com.example.cardIssuance.dto;

import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;

@Data
public class SpendRequest {
    @NotNull
    private BigDecimal amount;
}
