package com.library.repository;

import java.util.ArrayList;
import java.util.List;

/**
 * BookRepository — Data access layer for managing books.
 * This class simulates a repository that interacts with a data source.
 */
public class BookRepository {

    private final List<String> books = new ArrayList<>();

    public BookRepository() {
        // Pre-populate with sample data
        books.add("Effective Java by Joshua Bloch");
        books.add("Clean Code by Robert C. Martin");
        books.add("Design Patterns by Gang of Four");
        books.add("Head First Java by Kathy Sierra");
        books.add("Spring in Action by Craig Walls");
    }

    /**
     * Returns all books in the repository.
     */
    public List<String> findAll() {
        return new ArrayList<>(books);
    }

    /**
     * Searches for books containing the given keyword (case-insensitive).
     */
    public List<String> findByTitle(String keyword) {
        List<String> results = new ArrayList<>();
        for (String book : books) {
            if (book.toLowerCase().contains(keyword.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    /**
     * Adds a new book to the repository.
     */
    public void addBook(String book) {
        books.add(book);
        System.out.println("[BookRepository] Book added: " + book);
    }

    /**
     * Returns the total number of books.
     */
    public int count() {
        return books.size();
    }
}
