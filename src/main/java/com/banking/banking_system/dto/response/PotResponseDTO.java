package com.banking.banking_system.dto.response;

import com.banking.banking_system.common.enums.AccountType;
import com.banking.banking_system.common.enums.PotsStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PotResponseDTO {
    private Long id;
    private String title;
    private double balance;
    private String accountNumber;
    private PotsStatus potStatus;
    private AccountType accountType;
}
