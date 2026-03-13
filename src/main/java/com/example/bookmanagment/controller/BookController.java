package com.example.bookmanagment.controller;


import com.example.bookmanagment.dto.BookRequestDto;
import com.example.bookmanagment.dto.BookResponseDto;
import com.example.bookmanagment.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    
    @GetMapping
    public List<BookResponseDto> getBooks(){
        return bookService.getBooks();
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable UUID uuid){
        return ResponseEntity.ok(bookService.getBookByid(uuid));
    }

    @PostMapping("/add")
    public ResponseEntity<String> addBook(@RequestBody BookRequestDto bookRequest) {
        bookService.addBook(bookRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Book added");
    }

    @PutMapping("/update/{uuid}")
    public ResponseEntity<String> updateBook(@PathVariable UUID uuid, @RequestBody BookRequestDto bookRequest){
        bookService.updateBook(uuid, bookRequest);
        return ResponseEntity.ok("Book successfully updated");
    }

    @DeleteMapping("/delete/{uuid}")
    public ResponseEntity<String> deleteBook(@PathVariable UUID uuid){
        bookService.deleteBook(uuid);
        return ResponseEntity.ok("Book successfully deleted");
    }

}
