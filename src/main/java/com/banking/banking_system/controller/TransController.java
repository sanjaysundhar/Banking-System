package com.banking.banking_system.controller;
import com.banking.banking_system.dto.request.TransactionDTO;
import com.banking.banking_system.dto.request.TransactionFilterDTO;
import com.banking.banking_system.dto.response.TransactionResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.banking.banking_system.service.TransService;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")

public class TransController {

    @Autowired
    private TransService transService;

    @PostMapping("/filter")
    public ResponseEntity<List<TransactionResponseDTO>> getAllTransactionFiltered(@RequestBody TransactionFilterDTO request, Authentication authentication){

        String loggedInUser = authentication.getName();


        List<TransactionResponseDTO> transactions = transService.getFilterTrans(request.getAccountNumber(), request.getToAccountNo());

        return ResponseEntity.ok(transactions);
    }

    @PostMapping("/actNo")
    public ResponseEntity<List<TransactionResponseDTO>> getTransactionById(@RequestBody TransactionDTO request,Authentication authentication) {

        String loggedInUser = authentication.getName();

        List<TransactionResponseDTO> transactions = transService.getAllTransactionByAccount(request.getAccountNumber());
        return ResponseEntity.ok(transactions);
    }


}
