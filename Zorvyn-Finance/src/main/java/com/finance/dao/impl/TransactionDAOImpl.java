package com.finance.dao.impl;

import com.finance.dao.TransactionDAO;
import com.finance.entity.Transaction;
import com.finance.entity.Type;
import com.finance.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class TransactionDAOImpl implements TransactionDAO {

    @Autowired
    private TransactionRepository repository;

    @Override
    public Transaction save(Transaction transaction) {
        return repository.save(transaction);
    }

    @Override
    public List<Transaction> findAll() {
        return repository.findAll();
    }

    @Override
    public List<Transaction> findByType(Type type) {
        return repository.findByType(type);
    }

    @Override
    public List<Transaction> findByCategory(String category) {
        return repository.findByCategory(category);
    }

    @Override
    public List<Transaction> findByDateRange(LocalDate start, LocalDate end) {
        return repository.findByDateBetween(start, end);
    }
}