package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.model.Transaction;
import org.acme.repository.TransactionRepository;

import java.util.List;

@ApplicationScoped
public class TransactionService {

    @Inject
    TransactionRepository repository;

    public List<Transaction> getAllTransactions() {
        return repository.listAll();
    }

    public Transaction createTransaction(Transaction transaction) {
        repository.persist(transaction);
        return transaction;
    }
}
