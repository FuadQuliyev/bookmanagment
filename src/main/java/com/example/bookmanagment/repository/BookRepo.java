package com.example.bookmanagment.repository;

import com.example.bookmanagment.entity.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepo {
    public List<Book> books = new ArrayList<>();
}
