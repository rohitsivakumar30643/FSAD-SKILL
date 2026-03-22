package com.example.skill6.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.skill6.model.Book;
@RestController
public class LibraryController {
    List<Book> bookList = new ArrayList<>();
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }
    @GetMapping("/count")
    public int getBookCount() {
        return 100;
    }
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }
    @GetMapping("/books")
    public List<String> getBooks() {
        List<String> books = new ArrayList<>();
        books.add("Java Programming");
        books.add("Spring Boot Guide");
        books.add("Data Structures");
        return books;
    }
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book ID: " + id;
    }
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book titled: " + title;
    }
    @GetMapping("/author/{name}")
    public String authorName(@PathVariable String name) {
        return "Books written by Author: " + name;
    }
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}