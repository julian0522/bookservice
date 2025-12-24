package com.julian.bookservice.model;

public class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean read = false;

    public Book() {
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean getRead() {
        return read;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setRead(Boolean read) {
        this.read = read;
    }
}
