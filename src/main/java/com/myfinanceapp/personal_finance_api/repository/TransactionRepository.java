package com.myfinanceapp.personal_finance_api.repository;

import com.myfinanceapp.personal_finance_api.model.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository {

    Transaction save(Transaction transaction);

    Optional<Transaction> findById(Long id);

    List<Transaction> findAll();

    void deleteById(Long id);
}
