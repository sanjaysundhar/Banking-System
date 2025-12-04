package com.banking.banking_system.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InterestResponseDTO {
    private String accountNumber;
    private double interestRate;
    private double updatedBalance;
}
