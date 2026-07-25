package com.library.service;

import com.library.repository.BookRepository;
import java.util.List;

/**
 * BookService — Service layer for library operations.
 * Depends on BookRepository, which is injected via setter (DI).
 */
public class BookService {

    private BookRepository bookRepository;

    /**
     * Setter method for dependency injection.
     * Spring uses this to inject the BookRepository bean.
     */
    public void setBookRepository(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        System.out.println("[BookService] BookRepository has been injected via setter.");
    }

    public BookRepository getBookRepository() {
        return bookRepository;
    }

    /**
     * Lists all available books.
     */
    public void listAllBooks() {
        List<String> books = bookRepository.findAll();
        System.out.println("\n--- All Books in Library (" + books.size() + ") ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + books.get(i));
        }
    }

    /**
     * Searches books by a keyword in the title.
     */
    public void searchBooks(String keyword) {
        List<String> results = bookRepository.findByTitle(keyword);
        System.out.println("\n--- Search Results for '" + keyword + "' (" + results.size() + " found) ---");
        if (results.isEmpty()) {
            System.out.println("  No books found matching '" + keyword + "'.");
        } else {
            for (String book : results) {
                System.out.println("  • " + book);
            }
        }
    }

    /**
     * Adds a new book to the library.
     */
    public void addBook(String title) {
        bookRepository.addBook(title);
    }

    /**
     * Returns the total count of books.
     */
    public int getBookCount() {
        return bookRepository.count();
    }
}
