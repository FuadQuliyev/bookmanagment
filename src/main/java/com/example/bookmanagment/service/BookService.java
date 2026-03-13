package com.example.bookmanagment.service;

import com.example.bookmanagment.dto.BookRequestDto;
import com.example.bookmanagment.dto.BookResponseDto;

import java.util.List;
import java.util.UUID;

public interface BookService {
    void addBook(BookRequestDto bookRequest);
    List<BookResponseDto> getBooks();
    BookResponseDto getBookByid(UUID uuid);
    void updateBook(UUID uuid, BookRequestDto bookRequest);
    void deleteBook(UUID uuid);
}
