package com.banking.banking_system.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class DepositPotDTO {
    private Long potId;
    private double amount;
}
