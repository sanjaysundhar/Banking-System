package com.banking.banking_system.service;

import com.banking.banking_system.dto.request.DepositPotDTO;
import com.banking.banking_system.dto.request.PotDTO;
import com.banking.banking_system.dto.response.PotResponseDTO;
import com.banking.banking_system.model.Pots;

import java.util.List;

public interface PotService {

    PotResponseDTO createPots(PotDTO request);

    PotResponseDTO depositInPots(DepositPotDTO request);

    List<PotResponseDTO> getPotsByAccount(String accountNumber);

    PotResponseDTO closePot(Long potId);

}
