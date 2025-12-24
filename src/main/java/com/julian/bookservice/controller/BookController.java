package com.julian.bookservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.julian.bookservice.model.Book;
import com.julian.bookservice.service.BookService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/api/books")
public class BookController {    
    private final BookService bookService;

    // Inyectamos la dependencia por medio del constructor del controlador
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAll() {
        return bookService.findAll();
    }

    @GetMapping("/{isbn}")
    public Book getByIsbn(@PathVariable( required = true) String isbn) {
        return bookService.findByIsbn(isbn);
    }

    @PostMapping
    public Book newBook(@RequestBody Book book) {
        return bookService.createBook(book);
    }

    @PutMapping("/{isbn}")
    public Book updateBook(@PathVariable String isbn, @RequestBody Book book) {
        return bookService.updateBook(isbn, book);
    }

    @DeleteMapping("/{isbn}")
    public void deleteBook(@PathVariable String isbn){
        bookService.deleteBook(isbn);
    }

    @PatchMapping("/{isbn}")
    public Book readingBook(@PathVariable String isbn){
        return bookService.readingBook(isbn);
    }
}
