package com.banking.banking_system.serviceImp;
import com.banking.banking_system.common.enums.AccountStatus;
import com.banking.banking_system.common.enums.AccountType;
import com.banking.banking_system.common.enums.TransactionStatus;
import com.banking.banking_system.common.enums.TransactionType;
import com.banking.banking_system.dto.request.TransferDTO;
import com.banking.banking_system.dto.response.DepositResponseDTO;
import com.banking.banking_system.dto.response.TransferResponseDTO;
import com.banking.banking_system.dto.response.WithdrawResponseDTO;
import com.banking.banking_system.exception.AccountNotFoundException;
import com.banking.banking_system.model.Transaction;
import com.banking.banking_system.model.User;


import com.banking.banking_system.model.Account;
import com.banking.banking_system.repository.TransRepository;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.banking.banking_system.repository.AccountRepository;
import com.banking.banking_system.repository.UserRepository;
import com.banking.banking_system.service.AccountService;

import java.time.LocalDateTime;
import java.util.UUID;


@Service
@Transactional
public class AccountServiceImp implements AccountService {

    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TransRepository transRepository;


    @Override
    public Account createAccount(String username, Account account){
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found."));

        String accountNumber = "ACC" + System.currentTimeMillis();
        account.setAccountNumber(accountNumber);
        account.setAccountStatus(AccountStatus.ACTIVE);
        account.setUser(user);
        account.setHolderName(user.getFirstName() + " "+ user.getLastName());
        account.setInterestRate(account.getInterestRate());
        account.setBalance(0.0);

        if (accountRepository.existsByAccountNumber(account.getAccountNumber())) {
            throw new RuntimeException("Account number already exists!");
        }

        if (account.getAccountType().equals(AccountType.SAVINGS)) {
            if (account.getInterestRate() == 0) account.setInterestRate(5.0);
            account.setOverDraftLimit(0.0);
        } else if (account.getAccountType().equals(AccountType.CURRENT)) {
            account.setInterestRate(0.0);
            if (account.getOverDraftLimit() == 0) account.setOverDraftLimit(5000.0);
        }

        return accountRepository.save(account);

    }



    @Transactional
    @Override
    public DepositResponseDTO deposit(String username, String accountNumber, double amount){

        User user = userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found."));

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));

        if (!account.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Account doesn't belong to this user.");
        }


        account.setBalance(account.getBalance()+amount);

        accountRepository.save(account);

        return new DepositResponseDTO(account.getAccountNumber(),amount,account.getBalance());

    }


    @Transactional
    @Override
    public WithdrawResponseDTO withdraw(String username, String accountNumber, double amount) {

        User user = userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found."));

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));

        if (!account.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Account doesn't belong to this user.");
        }

        if (account.getBalance() < amount){
            throw new RuntimeException("Insufficient fund.");
        }

        account.setBalance(account.getBalance() - amount);

        accountRepository.save(account);

        return new WithdrawResponseDTO(account.getAccountNumber(),amount,account.getBalance());
    }


    @Transactional
    @Override
    public TransferResponseDTO transfer(String username, TransferDTO transferDTO){

        User user = userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found."));

        Account fromAccount = accountRepository.findByAccountNumber(transferDTO.getFromAccountNo())
                .orElseThrow(() -> new AccountNotFoundException(
                        "Source account not found: " + transferDTO.getFromAccountNo()));

        if (!fromAccount.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized: You cannot transfer from this account");
        }

        Account toAccount = accountRepository.findByAccountNumber(transferDTO.getToAccountNo())
                .orElseThrow(() -> new AccountNotFoundException("Destination account not found: " + transferDTO.getToAccountNo()));



        if (fromAccount.getBalance() < transferDTO.getAmount()) {
            throw new RuntimeException("Insufficient balance in account: " + fromAccount.getAccountNumber());
        }


        fromAccount.setBalance(fromAccount.getBalance() - transferDTO.getAmount() );
        toAccount.setBalance(toAccount.getBalance() + transferDTO.getAmount() );

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        String txnId = generateTransactionId();
        Transaction tx = new Transaction();
        tx.setAccount(fromAccount);
        tx.setToAccountNo(toAccount.getAccountNumber());
        tx.setAmount(transferDTO.getAmount());
        tx.setDescription(transferDTO.getDescription());
        tx.setTransactionId(txnId);
        tx.setTransactionType(TransactionType.TRANSFER);
        tx.setTransactionStatus(TransactionStatus.SUCCESS);
        tx.setTransactionDate(LocalDateTime.now());

        Transaction savedTx = transRepository.save(tx);


        TransferResponseDTO response = new TransferResponseDTO();
        response.setFromActNo(fromAccount.getAccountNumber());
        response.setToActNo(toAccount.getAccountNumber());
        response.setTransferredAmount(transferDTO.getAmount());
        response.setUpdatedBalance(fromAccount.getBalance());
        response.setTransStatus(TransactionStatus.SUCCESS);
        response.setTransactionId(txnId);

        return response;
    }

    public String generateTransactionId() {
        return "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }






}
