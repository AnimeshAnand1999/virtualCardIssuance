package com.example.cardIssuance.dto;

import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;

@Data
public class CreateCardRequest {

    private String cardholderName;

    @NotNull
    private BigDecimal initialBalance;
}
