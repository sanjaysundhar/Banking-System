package com.banking.banking_system.dto.request;

import com.banking.banking_system.common.enums.AccountType;
import com.banking.banking_system.common.enums.AccountStatus;
import lombok.Data;

@Data
public class AdminAccountDTO {
    private Long id;
    private String accountNumber;
    private String holderName;
    private Double balance;
    private AccountType accountType;
    private AccountStatus accountStatus;
    private Double interest;
    private Double overDraftLimit;
}
