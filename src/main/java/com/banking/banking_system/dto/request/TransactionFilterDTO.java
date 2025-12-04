package com.banking.banking_system.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionFilterDTO {

    private String accountNumber;
    private String toAccountNo;

}
