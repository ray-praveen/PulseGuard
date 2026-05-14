package com.pulseguard.transaction_service.dto;


import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponse {
    private Long id;
    private String transactionId;
    private String userId;
    private BigDecimal amount;
    private String currency;
    private String status;
    private LocalDateTime createdAt;
}