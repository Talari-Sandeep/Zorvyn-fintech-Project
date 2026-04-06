package com.finance.controller;

import com.finance.dto.TransactionRequestDTO;
import com.finance.dto.TransactionResponseDTO;
import com.finance.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping
    public TransactionResponseDTO create(@RequestBody TransactionRequestDTO request) {
        return service.create(request);
    }

    @GetMapping
    public List<TransactionResponseDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/type")
    public List<TransactionResponseDTO> byType(@RequestParam String type) {
        return service.filterByType(type);
    }

    @GetMapping("/category")
    public List<TransactionResponseDTO> byCategory(@RequestParam String category) {
        return service.filterByCategory(category);
    }

    @GetMapping("/date")
    public List<TransactionResponseDTO> byDate(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {
        return service.filterByDate(start, end);
    }
}