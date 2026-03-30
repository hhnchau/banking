package net.kingpes.domain.repository;

import net.kingpes.domain.model.Transaction;

public interface TransactionRepository {
    Transaction save(Transaction transaction);
}
