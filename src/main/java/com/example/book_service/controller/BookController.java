package com.example.book_service.controller;

import com.example.book_service.model.Book;
import com.example.book_service.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Long id) {
        Book books = bookRepository.findById(id);
        return ResponseEntity.ok(books);
    }
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book bookCreated = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(bookCreated);
    }

    @GetMapping("/year/{year}")
    public  List<Book> getBooksByYear(@PathVariable int year) {
        return bookRepository.findByYear(year);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable long id) {
        int deleted = bookRepository.deleteById(id);
        if (deleted > 0) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

