package com.finance.service.impl;

import com.finance.dao.TransactionDAO;
import com.finance.dto.TransactionRequestDTO;
import com.finance.dto.TransactionResponseDTO;
import com.finance.entity.Transaction;
import com.finance.entity.Type;
import com.finance.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionDAO dao;

    @Override
    public TransactionResponseDTO create(TransactionRequestDTO request) {

        Transaction t = new Transaction();
        t.setAmount(request.getAmount());
        t.setType(Type.valueOf(request.getType().toUpperCase()));
        t.setCategory(request.getCategory());
        t.setDate(request.getDate());
        t.setDescription(request.getDescription());
        t.setUserId(request.getUserId());

        return mapToDTO(dao.save(t));
    }

    @Override
    public List<TransactionResponseDTO> getAll() {
        return dao.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<TransactionResponseDTO> filterByType(String type) {
        return dao.findByType(Type.valueOf(type.toUpperCase()))
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<TransactionResponseDTO> filterByCategory(String category) {
        return dao.findByCategory(category)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<TransactionResponseDTO> filterByDate(LocalDate start, LocalDate end) {
        return dao.findByDateRange(start, end)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private TransactionResponseDTO mapToDTO(Transaction t) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setId(t.getId());
        dto.setAmount(t.getAmount());
        dto.setType(t.getType().name());
        dto.setCategory(t.getCategory());
        dto.setDate(t.getDate());
        dto.setDescription(t.getDescription());
        dto.setUserId(t.getUserId());
        return dto;
    }
}