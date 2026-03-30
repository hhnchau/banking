package net.kingpes.application;

import jakarta.transaction.Transactional;
import net.kingpes.domain.model.Account;
import net.kingpes.domain.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CreditAccountUseCase {
    private final AccountRepository repository;

    public CreditAccountUseCase(AccountRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(Long id, BigDecimal amount) {
        Account account = repository.findById(id);

        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }

        account.deposit(amount);
        repository.save(account);
    }
}
