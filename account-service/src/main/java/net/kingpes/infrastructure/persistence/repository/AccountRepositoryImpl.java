package net.kingpes.infrastructure.persistence.repository;

import net.kingpes.domain.model.Account;
import net.kingpes.domain.repository.AccountRepository;
import net.kingpes.infrastructure.persistence.entity.AccountEntity;
import org.springframework.stereotype.Repository;

@Repository
public class AccountRepositoryImpl implements AccountRepository {

    private final SpringDataAccountRepository jpaRepo;

    public AccountRepositoryImpl(SpringDataAccountRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public Account save(Account account) {
        AccountEntity entity = toEntity(account);
        entity = jpaRepo.save(entity);
        return toDomain(entity);
    }

    @Override
    public Account findById(Long id) {
        AccountEntity entity = jpaRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Not Found"));
        return toDomain(entity);
    }

    @Override
    public Account findByUserId(String userId) {
        AccountEntity entity = jpaRepo.findByUserId(userId);
        return entity != null ? toDomain(entity) : null;
    }

    private AccountEntity toEntity(Account account){
        AccountEntity e = new AccountEntity();
        e.setId(account.getId());
        e.setUserId(account.getUserId());
        e.setBalance(account.getBalance());
        return e;
    }

    private Account toDomain(AccountEntity e){
        return new Account(e.getId(), e.getUserId(), e.getBalance());
    }
}
