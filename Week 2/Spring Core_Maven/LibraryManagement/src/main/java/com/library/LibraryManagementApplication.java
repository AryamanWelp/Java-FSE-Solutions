package com.library;

import com.library.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * LibraryManagementApplication — Main class to load the Spring context
 * and test the configuration.
 *
 * This class demonstrates:
 *   Exercise 1: Configuring a Basic Spring Application
 *   Exercise 2: Implementing Dependency Injection (setter injection)
 *   Exercise 4: Maven project setup with Spring dependencies
 */
public class LibraryManagementApplication {

    public static void main(String[] args) {
        System.out.println("===== LIBRARY MANAGEMENT APPLICATION =====\n");

        // Load the Spring application context from the XML configuration
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Retrieve the BookService bean from the context
        BookService bookService = context.getBean("bookService", BookService.class);

        // Verify that dependency injection worked
        System.out.println("BookService bean loaded: " + (bookService != null));
        System.out.println("BookRepository injected: " + (bookService.getBookRepository() != null));

        // List all books
        bookService.listAllBooks();

        // Search for books
        bookService.searchBooks("Java");
        bookService.searchBooks("Design");

        // Add a new book
        System.out.println();
        bookService.addBook("Java Concurrency in Practice by Brian Goetz");

        // List all books again to verify the addition
        bookService.listAllBooks();

        // Show total count
        System.out.println("\nTotal books in library: " + bookService.getBookCount());

        System.out.println("\n===== APPLICATION FINISHED SUCCESSFULLY =====");
    }
}
