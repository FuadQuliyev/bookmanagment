package com.example.bookmanagment.service;

import com.example.bookmanagment.dto.BookRequestDto;
import com.example.bookmanagment.dto.BookResponseDto;
import com.example.bookmanagment.entity.Book;
import com.example.bookmanagment.exception.BookNotFoundException;
import com.example.bookmanagment.repository.BookRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepo bookRepository;

    @Override
    public void addBook(BookRequestDto bookRequest) {
        Book book = new Book();
        book.setCategory(bookRequest.getCategory());
        book.setAuthor(bookRequest.getAuthor());
        book.setName(bookRequest.getName());
        book.setDecsription(bookRequest.getDecsription());
        book.setPrice(bookRequest.getPrice());

        bookRepository.books.add(book);
    }

    @Override
    public List<BookResponseDto> getBooks() {
        List<BookResponseDto> responseBooks = new ArrayList<>();
        for(Book book: bookRepository.books){
            BookResponseDto responseDto = new BookResponseDto();
            responseDto.setCategory(book.getCategory());
            responseDto.setAuthor(book.getAuthor());
            responseDto.setName(book.getName());
            responseDto.setDecsription(book.getDecsription());
            responseDto.setPrice(book.getPrice());

            responseBooks.add(responseDto);
        }

        return responseBooks;
    }

    @Override
    public BookResponseDto getBookByid(UUID uuid) {
        for(Book book: bookRepository.books){
            if(book.getUuid().equals(uuid)) {
                BookResponseDto responseDto = new BookResponseDto();
                responseDto.setCategory(book.getCategory());
                responseDto.setAuthor(book.getAuthor());
                responseDto.setName(book.getName());
                responseDto.setDecsription(book.getDecsription());
                responseDto.setPrice(book.getPrice());

                return responseDto;
            }
        }
        throw new BookNotFoundException("Book not found");
    }

    @Override
    public void updateBook(UUID uuid, BookRequestDto requestDto) {
        for(Book book: bookRepository.books){
            if(book.getUuid().equals(uuid)) {
                book.setCategory(requestDto.getCategory());
                book.setAuthor(requestDto.getAuthor());
                book.setName(requestDto.getName());
                book.setDecsription(requestDto.getDecsription());
                book.setPrice(requestDto.getPrice());
                return;
            }
        }
        throw new BookNotFoundException("Book not found");
    }

    @Override
    public void deleteBook(UUID uuid) {
        for(Book book: bookRepository.books){
            if(book.getUuid().equals(uuid)) {
                bookRepository.books.remove(book);
            }
        }
        throw new BookNotFoundException("Book not found");
    }
}
