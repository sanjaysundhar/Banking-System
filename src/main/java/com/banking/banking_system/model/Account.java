package com.banking.banking_system.model;


import com.banking.banking_system.common.enums.AccountStatus;
import com.banking.banking_system.common.enums.AccountType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table (name = "accounts")
public class Account extends Auditable{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column (unique = true, nullable = false)

    private String accountNumber;

    private String holderName;
    private int pin;
    private Double  balance = 0.0;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    @Column(nullable = false)
    private Double interestRate = 0.0;
    private Double overDraftLimit;
    private AccountStatus accountStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @OneToMany (mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transaction> transactions = new ArrayList<>();

    @OneToMany (mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pots> pots = new ArrayList<>();
}
