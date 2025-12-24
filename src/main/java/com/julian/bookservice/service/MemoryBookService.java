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
        return books.stream().filter(b -> b.getRead()).toList();
    }
    
    /**
     * Obtiene un libro por su identificadorunico {isbn}
     * 
     * @param isbn El identificador único (ISBN) del libro por el que se quiere buscar
     * @return El objeto {@link Book} que se encontro, {@code null} en caso de no encontrarlo.
     */
    @Override
    public Book findByIsbn(String isbn) {
        return books.stream()
            .filter(b -> isbn.equalsIgnoreCase(b.getIsbn()))
            .findFirst()
            .orElse(null);
    }

    /**
     * Crea un libro nuevo
     * 
     * @param book El Objeto {@link Book} a agregar en la lista en memoria
     * @return El objeto {@link Book} que se creo, {@code null} en caso de no encontrarlo.
     */
    @Override
    public Book createBook(Book book) {

        if (findByIsbn(book.getIsbn()) != null) {
            return null;
        }

        books.add(book);
        return book;
    }

    /**
     * Modifica un libro basandose en su identificador unico {isbn}
     * 
     * @param isbn El identificador único (ISBN) del libro por el que se quiere actualizar
     * @param book El objeto {@link Book} con los nuevos valores a actualizar
     * @return El objeto {@link Book} que se modifico, {@code null} en caso de no encontrarlo.
     */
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

    /**
     * Crea un libro nuevo
     * 
     * @param book El Objeto {@link Book} a agregar en la lista en memoria
     * @return El objeto {@link Book} que se creo, {@code null} en caso de no encontrarlo.
     */
    @Override
    public void deleteBook(String isbn) {
        books.removeIf(b -> b.getIsbn().equalsIgnoreCase(isbn));
    }

    /**
     * Marca un libro como leído basándose en su código ISBN.
     * <p>
     * El método busca el libro en el repositorio; si lo encuentra, actualiza su estado 
     * a leído y devuelve la instancia del libro. Si no se encuentra, devuelve null.
     * </p>
     *
     * @param isbn El identificador único (ISBN) del libro que se desea marcar como leído.
     * @return El objeto {@link Book} actualizado si se encontró; {@code null} en caso contrario.
     */
    @Override   
    public Book readingBook(String isbn) {
        var searchBook = findByIsbn(isbn);
        if (searchBook != null){
            searchBook.setRead(true);
        }
        return searchBook;
    }

}
