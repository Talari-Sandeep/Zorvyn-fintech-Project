package com.finance.service.impl;

import com.finance.repository.TransactionRepository;
import com.finance.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    @Autowired
    private TransactionRepository repo;

    @Override
    public Double getTotalIncome() {
        return repo.getTotalIncome() != null ? repo.getTotalIncome() : 0.0;
    }

    @Override
    public Double getTotalExpense() {
        return repo.getTotalExpense() != null ? repo.getTotalExpense() : 0.0;
    }

    @Override
    public Double getNetBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    @Override
    public Map<String, Double> getCategoryWiseTotals() {

        List<Object[]> results = repo.getCategoryWiseTotals();
        Map<String, Double> map = new HashMap<>();

        for (Object[] row : results) {
            String category = (String) row[0];
            Double total = (Double) row[1];
            map.put(category, total);
        }

        return map;
    }
}