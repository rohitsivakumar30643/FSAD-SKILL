package com.example.skill6.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.skill6.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1 Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    // 2 Total book count
    @GetMapping("/count")
    public int getBookCount() {
        return 100;
    }

    // 3 Sample price
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }

    // 4 List of book titles
    @GetMapping("/books")
    public List<String> getBooks() {

        List<String> books = new ArrayList<>();
        books.add("Java Programming");
        books.add("Spring Boot Guide");
        books.add("Data Structures");

        return books;
    }

    // 5 Get book by id
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book ID: " + id;
    }

    // 6 Search book by title
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book titled: " + title;
    }

    // 7 Author name
    @GetMapping("/author/{name}")
    public String authorName(@PathVariable String name) {
        return "Books written by Author: " + name;
    }

    // 8 Add new book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {

        bookList.add(book);
        return "Book added successfully!";
    }

    // 9 View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {

        return bookList;
    }
}