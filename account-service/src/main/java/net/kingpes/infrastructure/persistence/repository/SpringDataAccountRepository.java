package net.kingpes.infrastructure.persistence.repository;

import net.kingpes.infrastructure.persistence.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataAccountRepository extends JpaRepository<AccountEntity, Long> {
    AccountEntity findByUserId(String userId);
}
