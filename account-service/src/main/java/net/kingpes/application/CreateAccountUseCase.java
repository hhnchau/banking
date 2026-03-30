package net.kingpes.application;

import jakarta.transaction.Transactional;
import net.kingpes.domain.model.Account;
import net.kingpes.domain.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateAccountUseCase {

    private final AccountRepository repository;

    /// DI
    public CreateAccountUseCase(AccountRepository repository){
        this.repository = repository;
    }

    @Transactional
    public Account execute(String userId){
        if(userId == null || userId.isBlank()){
            throw new IllegalArgumentException("userId is required");
        }

        if(repository.findByUserId(userId) != null){
            throw new IllegalArgumentException("Account already exists");
        }
        Account account = Account.create(userId);
        return repository.save(account);
    }
}
