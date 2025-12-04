package com.banking.banking_system.serviceImp;
import com.banking.banking_system.dto.response.TransactionResponseDTO;
import jakarta.transaction.Transactional;
import com.banking.banking_system.model.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.banking.banking_system.repository.AccountRepository;
import com.banking.banking_system.repository.TransRepository;
import com.banking.banking_system.service.TransService;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@Transactional
public class TransServiceImp implements TransService {

    private final TransRepository transRepository;

    @Autowired
    public TransServiceImp(TransRepository  transRepository , AccountRepository accountRepository){
        this.transRepository = transRepository;
    }



    @Override
    public List<TransactionResponseDTO> getFilterTrans(String fromAccountNo,String toAccountNo){

        List<Transaction> filteredTxs = transRepository.findByAccount_AccountNumberAndToAccountNo(fromAccountNo, toAccountNo);

        return filteredTxs.stream().map(tx -> {
            TransactionResponseDTO dto = new TransactionResponseDTO();
            dto.setTransactionId(tx.getTransactionId());
            dto.setAccountNumber(tx.getAccount() != null ? tx.getAccount().getAccountNumber() : null);
            dto.setToAccountNo(tx.getToAccountNo());
            dto.setAmount(tx.getAmount());
            dto.setTransactionType(tx.getTransactionType());
            dto.setTransactionStatus(tx.getTransactionStatus());
            dto.setDescription(tx.getDescription());
            dto.setTransactionDate(tx.getTransactionDate());
            return dto;
        }).collect(Collectors.toList());

    }

    @Override
    public List<TransactionResponseDTO> getAllTransactionByAccount(String accountNumber) {
        List<Transaction> outgoing = transRepository.findByAccount_AccountNumber(accountNumber);

        List<Transaction> incoming = transRepository.findByToAccountNo(accountNumber);

        List<Transaction> allTxs = Stream.concat(outgoing.stream(), incoming.stream())
                .sorted(Comparator.comparing(Transaction::getTransactionDate).reversed())
                .collect(Collectors.toList());

        return allTxs.stream().map(tx -> {
            TransactionResponseDTO dto = new TransactionResponseDTO();
            dto.setTransactionId(tx.getTransactionId());
            dto.setAccountNumber(tx.getAccount() != null ? tx.getAccount().getAccountNumber() : null);
            dto.setToAccountNo(tx.getToAccountNo());
            dto.setAmount(tx.getAmount());
            dto.setTransactionType(tx.getTransactionType());
            dto.setTransactionStatus(tx.getTransactionStatus());
            dto.setDescription(tx.getDescription());
            dto.setTransactionDate(tx.getTransactionDate());
            return dto;
        }).collect(Collectors.toList());
    }

}
