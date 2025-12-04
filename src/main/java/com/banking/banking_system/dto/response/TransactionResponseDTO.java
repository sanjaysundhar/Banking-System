package com.banking.banking_system.dto.response;

import com.banking.banking_system.common.enums.TransactionStatus;
import com.banking.banking_system.common.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponseDTO {
    private String transactionId;
    private String accountNumber;
    private String toAccountNo;
    private double amount;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;
    private String description;
    private LocalDateTime transactionDate;
}
