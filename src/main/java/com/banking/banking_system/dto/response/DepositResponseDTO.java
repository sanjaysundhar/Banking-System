package com.banking.banking_system.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DepositResponseDTO {
    private String accountNumber;
    private double depositedAmount;
    private double updatedBalance;
}
