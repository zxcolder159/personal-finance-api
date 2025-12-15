package com.myfinanceapp.personal_finance_api.repository;


import com.myfinanceapp.personal_finance_api.model.Transaction;
import jakarta.persistence.*;
import jakarta.transaction.*;
import org.springframework.stereotype.*;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class CustomTransactionRepositoryImpl implements TransactionRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Transaction save(Transaction transaction) {
        if(transaction.getId() == null) {
            entityManager.persist(transaction);
            return transaction;
        } else {
            return entityManager.merge(transaction);
        }
    }

    @Override
    public Optional<Transaction> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Transaction.class, id));
    }

    @Override
    public List<Transaction> findAll() {
        return entityManager.createQuery("SELECT t FROM Transaction t", Transaction.class).getResultList();
    }

    @Override
    public void deleteById(Long id) {
        Transaction transactionToDelete = entityManager.find(Transaction.class, id);
        if(transactionToDelete != null) {
            entityManager.remove(transactionToDelete);
        }

    }
}
