package com.banking.banking_system.service;

import com.banking.banking_system.dto.response.TransactionResponseDTO;

import java.util.List;

public interface TransService {


    List<TransactionResponseDTO> getAllTransactionByAccount(String  accountNumber);

    List<TransactionResponseDTO> getFilterTrans(String fromAccountNo, String toAccountNo);
}
