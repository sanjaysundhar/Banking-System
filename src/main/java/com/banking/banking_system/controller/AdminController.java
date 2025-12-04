package com.banking.banking_system.controller;
import com.banking.banking_system.common.enums.AccountStatus;
import com.banking.banking_system.dto.request.AdminAccountDTO;
import com.banking.banking_system.dto.request.InterestDTO;
import com.banking.banking_system.dto.response.AllAccountResponseDTO;
import com.banking.banking_system.dto.response.InterestResponseDTO;
import com.banking.banking_system.dto.response.SingleAccountDTO;
import com.banking.banking_system.model.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.banking.banking_system.service.AccountService;
import com.banking.banking_system.service.AdminService;



import java.util.List;

@Controller
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private AccountService accountService;



    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/createAccount/{id}")
    public ResponseEntity<AdminAccountDTO> createAccount(@PathVariable Long id, @RequestBody Account account, Authentication authentication){

        String loggedInAdmin = authentication.getName();

        Account saved = adminService.createAccount(id, account);

        AdminAccountDTO dto = new AdminAccountDTO();
        dto.setId(saved.getId());
        dto.setAccountNumber(saved.getAccountNumber());
        dto.setHolderName(saved.getHolderName());
        dto.setAccountType(saved.getAccountType());
        dto.setBalance(saved.getBalance());
        dto.setAccountStatus(AccountStatus.ACTIVE);
        dto.setInterest(saved.getInterestRate());
        dto.setOverDraftLimit(saved.getOverDraftLimit());

        return ResponseEntity.ok(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/addInterest")
    public ResponseEntity<InterestResponseDTO> addInterest(@RequestBody InterestDTO request,Authentication authentication) {

        String loggedInAdmin = authentication.getName();

        InterestResponseDTO response = adminService.addInterest(request.getAccountNumber());
        return ResponseEntity.ok(response);
    }



    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/accounts")
    public ResponseEntity<List<AllAccountResponseDTO>> getAllAccounts(Authentication authentication) {

        String loggedInAdmin = authentication.getName();

        List<AllAccountResponseDTO> response = adminService.getAllAccounts().stream()
                .map(a -> {
                    AllAccountResponseDTO dto = new AllAccountResponseDTO();
                    dto.setId(a.getId());
                    dto.setAccountNumber(a.getAccountNumber());
                    dto.setHolderName(a.getHolderName());
                    dto.setBalance(a.getBalance());
                    dto.setAccountType(a.getAccountType());
                    dto.setAccountStatus(a.getAccountStatus());
                    dto.setInterestRate(a.getInterestRate());
                    dto.setOverDraftLimit(a.getOverDraftLimit());
                    return dto;
                }).toList();
        return ResponseEntity.ok(response);
    }



    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/accounts/{accountNumber}")
    public ResponseEntity<SingleAccountDTO> getAccountByNumber(@PathVariable String accountNumber,Authentication authentication) {

        String loggedInAdmin = authentication.getName();

        SingleAccountDTO dto = adminService.getByActNo(accountNumber);
        return ResponseEntity.ok(dto);
    }


}
