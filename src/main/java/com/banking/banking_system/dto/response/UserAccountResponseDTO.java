package com.banking.banking_system.dto.response;

import lombok.Data;

@Data
public class UserAccountResponseDTO {
    private Long id;
    private String accountNumber;
    private String holderName;
    private String accountType;
    private double balance;
    private double interestRate;
    private double overdraftLimit;
    private String accountStatus;
}
