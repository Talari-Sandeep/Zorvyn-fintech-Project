package com.finance.service;

import java.util.Map;

public interface AnalyticsService {

    Double getTotalIncome();

    Double getTotalExpense();

    Double getNetBalance();

    Map<String, Double> getCategoryWiseTotals();
}