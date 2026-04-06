package com.finance.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TransactionResponseDTO {
    private Long id;
    private Double amount;
    private String type;
    private String category;
    private LocalDate date;
    private String description;
    private Long userId;
}