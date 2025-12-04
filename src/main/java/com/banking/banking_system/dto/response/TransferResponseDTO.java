package com.banking.banking_system.dto.response;

import com.banking.banking_system.common.enums.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferResponseDTO {
    private String fromActNo;
    private String toActNo;
    private double transferredAmount;
    private double updatedBalance;
    private String transactionId;
    private TransactionStatus transStatus;

}
