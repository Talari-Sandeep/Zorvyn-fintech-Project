package com.finance.controller;

import com.finance.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService service;

    @GetMapping("/income")
    public Double getIncome() {
        return service.getTotalIncome();
    }

    @GetMapping("/expense")
    public Double getExpense() {
        return service.getTotalExpense();
    }

    @GetMapping("/balance")
    public Double getBalance() {
        return service.getNetBalance();
    }

    @GetMapping("/category")
    public Map<String, Double> getCategoryTotals() {
        return service.getCategoryWiseTotals();
    }
}