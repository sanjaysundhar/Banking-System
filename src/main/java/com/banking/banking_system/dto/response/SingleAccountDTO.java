package com.banking.banking_system.dto.response;

import com.banking.banking_system.common.enums.AccountStatus;
import com.banking.banking_system.common.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SingleAccountDTO {

    private Long id;
    private String accountNumber;
    private String holderName;
    private Double balance;
    private AccountType accountType;
    private AccountStatus accountStatus;
    private Double interestRate;
    private Double overDraftLimit;
}
