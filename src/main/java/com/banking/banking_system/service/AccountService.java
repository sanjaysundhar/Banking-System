package com.banking.banking_system.service;

import com.banking.banking_system.dto.request.TransferDTO;
import com.banking.banking_system.dto.response.DepositResponseDTO;
import com.banking.banking_system.dto.response.TransferResponseDTO;
import com.banking.banking_system.dto.response.WithdrawResponseDTO;
import com.banking.banking_system.model.Account;

public interface AccountService {

    Account createAccount (String username,Account account);

    DepositResponseDTO deposit(String username, String accountNo, double amount);

    WithdrawResponseDTO withdraw(String username, String accountNumber, double amount);

    TransferResponseDTO transfer(String username, TransferDTO transferDTO);

}


