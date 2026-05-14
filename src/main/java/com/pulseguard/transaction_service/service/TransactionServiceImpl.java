package com.pulseguard.transaction_service.service;

import com.pulseguard.transaction_service.dto.TransactionRequest;
import com.pulseguard.transaction_service.dto.TransactionResponse;
import com.pulseguard.transaction_service.entity.Transaction;
import com.pulseguard.transaction_service.exception.ResourceNotFoundException;
import com.pulseguard.transaction_service.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository repository;

    @Override
    public TransactionResponse createTransaction(TransactionRequest request) {
        Transaction transaction = Transaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .userId(request.getUserId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status("PENDING")
                .createdAt(LocalDateTime.now())
                .build();

        Transaction saved = repository.save(transaction);
        return map(saved);
    }

    @Override
    public TransactionResponse getTransactionById(Long id) {
        Transaction transaction = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));

        return map(transaction);
    }

    private TransactionResponse map(Transaction t) {
        return TransactionResponse.builder()
                .id(t.getId())
                .transactionId(t.getTransactionId())
                .userId(t.getUserId())
                .amount(t.getAmount())
                .currency(t.getCurrency())
                .status(t.getStatus())
                .createdAt(t.getCreatedAt())
                .build();
    }
}