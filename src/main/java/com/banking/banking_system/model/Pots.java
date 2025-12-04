package com.banking.banking_system.model;


import com.banking.banking_system.common.enums.AccountType;
import com.banking.banking_system.common.enums.PotsStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table (name = "pots")


public class Pots {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String title;
    private double balance = 0.0;
    private AccountType accountType;


    @Enumerated(EnumType.STRING)
    private PotsStatus potStatus = PotsStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "account_id")
    private Account account;

}
