package com.banking.banking_system.controller;
import com.banking.banking_system.dto.request.DepositDTO;
import com.banking.banking_system.dto.request.TransferDTO;
import com.banking.banking_system.dto.request.UserAccountDTO;
import com.banking.banking_system.dto.request.WithdrawDTO;
import com.banking.banking_system.dto.response.DepositResponseDTO;
import com.banking.banking_system.dto.response.TransferResponseDTO;
import com.banking.banking_system.dto.response.UserAccountResponseDTO;
import com.banking.banking_system.dto.response.WithdrawResponseDTO;
import com.banking.banking_system.model.Account;
import org.springframework.security.core.Authentication;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import com.banking.banking_system.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private ModelMapper modelMapper;


    @PostMapping("/create")
    public ResponseEntity<UserAccountResponseDTO> createAccount(@RequestBody UserAccountDTO accountDTO) {

        String loggedInUsername = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        Account account = modelMapper.map(accountDTO, Account.class);

        Account savedAccount = accountService.createAccount(loggedInUsername, account);

        UserAccountResponseDTO response = modelMapper.map(savedAccount, UserAccountResponseDTO.class);

        return ResponseEntity.ok(response);
    }


    @PostMapping("/deposit")
    public ResponseEntity<DepositResponseDTO> deposit(@RequestBody DepositDTO request, Authentication authentication){

        String loggedInUser = authentication.getName();
        DepositResponseDTO responseDTO = accountService.deposit(loggedInUser, request.getAccountNumber(), request.getAmount());

        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<WithdrawResponseDTO> withdraw(@RequestBody WithdrawDTO request, Authentication authentication){

        String loggedInUser = authentication.getName();
        WithdrawResponseDTO response = accountService.withdraw(loggedInUser, request.getAccountNumber(), request.getAmount());

        return ResponseEntity.ok(response);
    }


    @PostMapping("/transfer")
    public ResponseEntity<TransferResponseDTO> transfer(@RequestBody TransferDTO request,Authentication authentication){

        String loggedInUser = authentication.getName();

        TransferResponseDTO response = accountService.transfer(loggedInUser,request);

        return ResponseEntity.ok(response);
    }



}
