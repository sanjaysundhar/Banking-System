package com.banking.banking_system.controller;
import com.banking.banking_system.dto.request.DepositPotDTO;
import com.banking.banking_system.dto.request.PotDTO;
import com.banking.banking_system.dto.response.PotResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.banking.banking_system.service.PotService;
import java.util.List;

@RestController
@RequestMapping("/api/pots")
public class PotController {

    @Autowired
    private PotService potService;

    @PostMapping("/create")
    public ResponseEntity<PotResponseDTO> createPot(@RequestBody PotDTO request, Authentication authentication)
    {
        String loggedInUser = authentication.getName();

        PotResponseDTO response = potService.createPots(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/deposit")
    public ResponseEntity<PotResponseDTO> depositToPot(@RequestBody DepositPotDTO request,Authentication authentication) {

        String loggedInUser = authentication.getName();

        PotResponseDTO response = potService.depositInPots(request);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/allPots")
    public ResponseEntity<List<PotResponseDTO>> getPotsByAccount(@RequestBody PotDTO request,Authentication authentication) {

        String loggedInUser = authentication.getName();

        List<PotResponseDTO> response = potService.getPotsByAccount(request.getAccountNumber());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/close")
    public ResponseEntity<PotResponseDTO> closePot(@RequestBody PotDTO request,Authentication authentication) {

        String loggedInUser = authentication.getName();

        PotResponseDTO response = potService.closePot(request.getId());

        return ResponseEntity.ok(response);
    }
}
