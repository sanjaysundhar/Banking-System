package com.banking.banking_system.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferDTO {
    private String fromAccountNo;
    private String toAccountNo;
    private double amount;
    private String description;
}
