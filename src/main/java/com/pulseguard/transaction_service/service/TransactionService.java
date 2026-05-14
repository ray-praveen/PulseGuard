package com.pulseguard.transaction_service.service;


import com.pulseguard.transaction_service.dto.TransactionRequest;
import com.pulseguard.transaction_service.dto.TransactionResponse;

public interface TransactionService {
    TransactionResponse createTransaction(TransactionRequest request);
    TransactionResponse getTransactionById(Long id);
}