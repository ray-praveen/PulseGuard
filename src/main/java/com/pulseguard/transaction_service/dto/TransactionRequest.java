package com.pulseguard.transaction_service.dto;


import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransactionRequest {

    @NotBlank
    private String userId;

    @NotNull
    @DecimalMin("1.0")
    private BigDecimal amount;

    @NotBlank
    private String currency;
}