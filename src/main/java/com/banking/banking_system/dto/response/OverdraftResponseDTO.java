package com.banking.banking_system.dto.response;


import com.banking.banking_system.common.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OverdraftResponseDTO {
    private Long id;
    private String accountNumber;
    private String holderName;
    private AccountType accountType;
    private Double overDraftLimit;
    private double balance;
}
