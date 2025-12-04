package com.banking.banking_system.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WithdrawResponseDTO {
    private String accountNumber;
    private double withdrawAmount;
    private double updatedBalance;
}
