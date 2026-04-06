package com.finance.dao;

import com.finance.entity.Transaction;
import com.finance.entity.Type;

import java.time.LocalDate;
import java.util.List;

public interface TransactionDAO {

    Transaction save(Transaction transaction);

    List<Transaction> findAll();

    List<Transaction> findByType(Type type);

    List<Transaction> findByCategory(String category);

    List<Transaction> findByDateRange(LocalDate start, LocalDate end);
}