package com.banking.banking_system.service;

import com.banking.banking_system.dto.response.InterestResponseDTO;
import com.banking.banking_system.dto.response.SingleAccountDTO;
import com.banking.banking_system.model.Account;


import java.util.List;
import java.util.Optional;

public interface AdminService {


    Account createAccount(Long userId, Account account);

    List<Account> getAllAccounts();

    InterestResponseDTO addInterest(String accountNo);

    SingleAccountDTO getByActNo (String accountNo);


}
