package com.example.bookmanagment.entity;

import com.example.bookmanagment.enums.Category;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;


@Data
public class Book {
    private UUID uuid;
    private Category category;
    private String author;
    private String name;
    private String decsription;
    private BigDecimal price;
    private String comment;
    private double rating;
    private int view;
    private String bookPhotoUrl;
    private ArrayList<User> users = new ArrayList<User>();
}
