package net.kingpes.domain.repository;

import net.kingpes.domain.model.Account;

public interface AccountRepository {
    Account save(Account account);
    Account findById(Long id);
    Account findByUserId(String userId);
}
