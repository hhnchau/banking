package net.kingpes.infrastructure.persistence.repository;

import net.kingpes.domain.model.Transaction;
import net.kingpes.domain.repository.TransactionRepository;
import net.kingpes.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.stereotype.Repository;

@Repository
public class TransactionRepositoryImpl implements TransactionRepository {
    private final SpringDataTransactionRepository jpaRepo;

    public TransactionRepositoryImpl(SpringDataTransactionRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public Transaction save(Transaction transaction) {
        TransactionEntity entity = toEntity(transaction);
        entity = jpaRepo.save(entity);
        return toDomain(entity);
    }

    private TransactionEntity toEntity(Transaction transaction) {
        TransactionEntity e = new TransactionEntity();
        e.setId(transaction.getId());
        e.setFromId(transaction.getFromId());
        e.setToId(transaction.getToId());
        e.setAmount(transaction.getAmount());
        e.setType(transaction.getType());
        e.setStatus(transaction.getStatus());
        e.setCreatedAt(transaction.getCreatedAt());
        return e;
    }

    private Transaction toDomain(TransactionEntity e) {
        return new Transaction(e.getId(), e.getFromId(), e.getToId(), e.getAmount(), e.getType(), e.getStatus(), e.getCreatedAt());
    }
}
