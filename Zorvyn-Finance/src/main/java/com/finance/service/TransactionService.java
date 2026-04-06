package com.finance.service;

import com.finance.dto.TransactionRequestDTO;
import com.finance.dto.TransactionResponseDTO;

import java.time.LocalDate;
import java.util.List;

public interface TransactionService {

    TransactionResponseDTO create(TransactionRequestDTO request);

    List<TransactionResponseDTO> getAll();

    List<TransactionResponseDTO> filterByType(String type);

    List<TransactionResponseDTO> filterByCategory(String category);

    List<TransactionResponseDTO> filterByDate(LocalDate start, LocalDate end);
}