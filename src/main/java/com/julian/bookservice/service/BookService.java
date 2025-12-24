package com.julian.bookservice.service;

import java.util.List;

import com.julian.bookservice.model.Book;

public interface BookService {
    List<Book> findAll();
    Book findByIsbn(String isbn);
    Book createBook(Book book);
    Book updateBook(String isbn,Book book);
    void deleteBook(String isbn);
    Book readingBook(String isbn);
}
