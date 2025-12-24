package com.julian.bookservice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.julian.bookservice.model.Book;

@Service
public class MemoryBookService implements BookService {

    private List<Book> books = new ArrayList<>();

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book findByIsbn(String isbn) {
        return books.stream().filter(b -> isbn.equalsIgnoreCase(b.getIsbn())).findFirst().orElse(null);
    }

    @Override
    public Book createBook(Book book) {

        if (findByIsbn(book.getIsbn()) != null) {
            return null;
        }

        books.add(book);
        return book;
    }

    @Override
    public Book updateBook(String isbn, Book book) {

        var searchBook = findByIsbn(isbn);
        if (searchBook != null){
            searchBook.setIsbn(isbn);
            searchBook.setTitle(book.getTitle());
            searchBook.setAuthor(book.getAuthor());
        }
        return searchBook;
    }

    @Override
    public void deleteBook(String isbn) {
        books.removeIf(b -> b.getIsbn().equalsIgnoreCase(isbn));
    }

}
