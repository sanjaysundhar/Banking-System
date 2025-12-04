package com.banking.banking_system.serviceImp;

import com.banking.banking_system.common.enums.AccountStatus;
import com.banking.banking_system.common.enums.AccountType;
import com.banking.banking_system.dto.response.InterestResponseDTO;
import com.banking.banking_system.dto.response.SingleAccountDTO;
import com.banking.banking_system.model.Account;
import com.banking.banking_system.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.banking.banking_system.repository.AccountRepository;
import com.banking.banking_system.repository.UserRepository;
import com.banking.banking_system.service.AdminService;



import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImp implements AdminService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AccountRepository accountRepository;


    @Override
    public Account createAccount(Long userId, Account account) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found."));

        String accountNumber = "ACC" + System.currentTimeMillis();

        account.setAccountNumber(accountNumber);
        account.setAccountStatus(AccountStatus.ACTIVE);
        account.setUser(user);
        account.setHolderName(user.getFirstName() + " " + user.getLastName());

        if (account.getBalance() == null) {
            account.setBalance(0.0);
        }

        if (accountRepository.existsByAccountNumber(account.getAccountNumber())) {
            throw new RuntimeException("Account number already exists!");
        }

        if (account.getAccountType().equals(AccountType.SAVINGS)) {
            if (account.getInterestRate() == null || account.getInterestRate() == 0.0) {
                account.setInterestRate(3.0); // default
            }

            if (account.getOverDraftLimit() != null && account.getOverDraftLimit() > 0) {
                throw new RuntimeException("Savings accounts cannot have overdraft limits.");
            }

            account.setOverDraftLimit(0.0);

        } else if (account.getAccountType().equals(AccountType.CURRENT)) {
            account.setInterestRate(0.0);

            if (account.getOverDraftLimit() == null || account.getOverDraftLimit() == 0.0) {
                account.setOverDraftLimit(5000.0);
            }

            if (account.getInterestRate() > 0) {
                throw new RuntimeException("Current accounts cannot have interest.");
            }
        }

        return accountRepository.save(account);
    }


    private String generateAccountNumber() {

        return "ACCT" + System.currentTimeMillis();
    }




    @Override
    public InterestResponseDTO addInterest(String accountNo ) {
        Account account = accountRepository.findByAccountNumber(accountNo)
                .orElseThrow(() -> new RuntimeException("Account Not Found."));

        if (!account.getAccountType().equals(AccountType.SAVINGS)) {
            throw new RuntimeException("Interest only applicable for savings account.");
        }

        double interestRate = account.getInterestRate();
        double interest = account.getBalance() * (interestRate / 100);

        account.setBalance(account.getBalance() + interest);

        accountRepository.save(account);

        return  new InterestResponseDTO(
                account.getAccountNumber(),
                account.getInterestRate(),
                account.getBalance()
        );


    }



    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public SingleAccountDTO getByActNo(String actNo){
        Account account = accountRepository.findByAccountNumber(actNo).orElseThrow(()-> new RuntimeException("Account not found."));

        SingleAccountDTO dto = new SingleAccountDTO();
        dto.setId(account.getId());
        dto.setHolderName(account.getHolderName());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setBalance(account.getBalance());
        dto.setAccountType(account.getAccountType());
        dto.setInterestRate(account.getInterestRate());
        dto.setOverDraftLimit(account.getOverDraftLimit());
        dto.setAccountStatus(account.getAccountStatus());

        return dto;
    }

}
