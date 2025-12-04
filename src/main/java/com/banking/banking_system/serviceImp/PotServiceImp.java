package com.banking.banking_system.serviceImp;


import com.banking.banking_system.common.enums.AccountType;
import com.banking.banking_system.common.enums.PotsStatus;
import com.banking.banking_system.dto.request.DepositPotDTO;
import com.banking.banking_system.dto.request.PotDTO;
import com.banking.banking_system.dto.response.PotResponseDTO;
import jakarta.transaction.Transactional;
import com.banking.banking_system.model.Account;
import com.banking.banking_system.model.Pots;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.banking.banking_system.repository.AccountRepository;
import com.banking.banking_system.repository.PotRepository;
import com.banking.banking_system.service.PotService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PotServiceImp implements PotService {

    @Autowired
    private PotRepository potRepository;
    @Autowired
    private AccountRepository accountRepository;

    @Override
    public PotResponseDTO createPots(PotDTO request) {

        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("Account not found for account number: " + request.getAccountNumber()));

        Pots pot = new Pots();
        pot.setAccount(account);
        pot.setTitle(request.getTitle());
        pot.setBalance(0.0);
        pot.setPotStatus(PotsStatus.ACTIVE);
        pot.setAccountType(AccountType.POT);

        Pots savedPot = potRepository.save(pot);

        PotResponseDTO response = new PotResponseDTO();
        response.setId(savedPot.getId());
        response.setTitle(savedPot.getTitle());
        response.setBalance(savedPot.getBalance());
        response.setAccountNumber(savedPot.getAccount().getAccountNumber());
        response.setPotStatus(savedPot.getPotStatus());
        response.setAccountType(savedPot.getAccountType());

        return response;
    }


    @Override
    public PotResponseDTO depositInPots(DepositPotDTO request){
        Pots pot = potRepository.findById(request.getPotId()).orElseThrow(() -> new RuntimeException("Pot doesn't exist."));

        if (pot.getPotStatus() == PotsStatus.CLOSED){
            throw new RuntimeException("Can't deposit into closed pot.");
        }

        if (pot.getAccount().getBalance() < request.getAmount()){
            throw  new RuntimeException("Insufficient amount in main account.");
        }

        pot.setBalance(pot.getBalance() + request.getAmount());
        pot.getAccount().setBalance(pot.getAccount().getBalance() - request.getAmount());

        Pots updatedPot = potRepository.save(pot);

        return new PotResponseDTO(
                updatedPot.getId(),
                updatedPot.getTitle(),
                updatedPot.getBalance(),
                updatedPot.getAccount().getAccountNumber(),
                updatedPot.getPotStatus(),
                updatedPot.getAccountType()
        );
    }

    public List<PotResponseDTO> getPotsByAccount(String accountNumber) {

        List<Pots> potsList = potRepository.findByAccount_AccountNumberOrderByIdAsc(accountNumber);

        return potsList.stream().map(pot -> new PotResponseDTO(
                pot.getId(),
                pot.getTitle(),
                pot.getBalance(),
                pot.getAccount().getAccountNumber(),
                pot.getPotStatus(),
                pot.getAccountType()
        )).collect(Collectors.toList());
    }


    public PotResponseDTO closePot(Long id){

        Pots pot = potRepository.findById(id).orElseThrow(()->new RuntimeException("Pot not found."));

        if (pot.getPotStatus() == PotsStatus.CLOSED){
            throw new RuntimeException("Pot is already closed.");
        }

        Account account = pot.getAccount();
        account.setBalance(account.getBalance() + pot.getBalance());

        pot.setBalance(0.0);
        pot.setPotStatus(PotsStatus.CLOSED);

        Pots updatedPot = potRepository.save(pot);
        return new PotResponseDTO(
                updatedPot.getId(),
                updatedPot.getTitle(),
                updatedPot.getBalance(),
                updatedPot.getAccount().getAccountNumber(),
                updatedPot.getPotStatus(),
                updatedPot.getAccountType()
        );
    }


}