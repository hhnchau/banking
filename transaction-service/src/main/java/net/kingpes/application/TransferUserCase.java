package net.kingpes.application;


import jakarta.transaction.Transactional;
import net.kingpes.domain.model.Transaction;
import net.kingpes.domain.repository.TransactionRepository;
import net.kingpes.infrastructure.client.AccountClient;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TransferUserCase {
    private final AccountClient accountClient;
    private final TransactionRepository transactionRepo;

    public TransferUserCase(AccountClient accountClient, TransactionRepository transactionRepo) {
        this.accountClient = accountClient;
        this.transactionRepo = transactionRepo;
    }

    @Transactional
    public void execute(Long fromId, Long toId, BigDecimal amount) {
        Transaction transaction = new Transaction(fromId, toId, amount, "TRANSFER", "PENDING");
        transactionRepo.save(transaction);
        try {
            accountClient.debit(fromId, amount);
            accountClient.credit(toId, amount);

            transaction = new Transaction(fromId, toId, amount, "TRANSFER", "SUCCESS");
            transactionRepo.save(transaction);
        } catch (Exception e) {
            transaction = new Transaction(fromId, toId, amount, "TRANSFER", "FAILED");
            transactionRepo.save(transaction);
            throw new RuntimeException("Transfer failed", e);
        }
    }
}
