package com.banking.banking_system.repository;

import com.banking.banking_system.model.Pots;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PotRepository extends JpaRepository<Pots, Long> {

    Optional<Pots> findById(Long id);


    List<Pots> findByAccount_AccountNumberOrderByIdAsc(String accountNumber);
}
