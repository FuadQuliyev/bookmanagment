package com.example.bookmanagment.dto;

import com.example.bookmanagment.enums.Category;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BookResponseDto {
    private Category category;
    private String author;
    private String name;
    private String decsription;
    private BigDecimal price;
}
