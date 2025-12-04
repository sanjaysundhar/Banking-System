package com.banking.banking_system.model;


import com.banking.banking_system.common.enums.TransactionStatus;
import com.banking.banking_system.common.enums.TransactionType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table (name = "transactions")

public class Transaction extends Auditable{

    @Id
    @GeneratedValue
    private Long id;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn( name = "account_id")
    private Account account;

    private String toAccountNo;
    private String transactionId;

    private double amount;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    private TransactionStatus transactionStatus = TransactionStatus.PENDING;

    private LocalDateTime transactionDate = LocalDateTime.now();

}
