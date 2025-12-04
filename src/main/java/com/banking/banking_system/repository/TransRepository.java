package com.banking.banking_system.repository;

import com.banking.banking_system.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccount_AccountNumber(String accountNumber);

    List<Transaction> findByToAccountNo(String toAccountNo);

    List<Transaction> findByAccount_AccountNumberAndToAccountNo(String accountNumber, String toAccountNo);

}
