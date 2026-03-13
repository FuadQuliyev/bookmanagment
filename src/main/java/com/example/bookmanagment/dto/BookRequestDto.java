package com.example.bookmanagment.dto;

import com.example.bookmanagment.enums.Category;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BookRequestDto {
    private Category category;
    private String author;
    private String name;
    private String decsription;
    private BigDecimal price;
}
