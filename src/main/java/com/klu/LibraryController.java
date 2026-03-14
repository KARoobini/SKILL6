package com.klu;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/library")
public class LibraryController {

    // In-memory book list
    private List<Book> bookList = new ArrayList<>();

    // 1. Welcome API
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    // 2. Count API
    @GetMapping("/count")
    public int totalBooks() {
        return 120;
    }

    // 3. Price API
    @GetMapping("/price")
    public double bookPrice() {
        return 499.99;
    }

    // 4. Get book titles
    @GetMapping("/books")
    public List<String> getBookTitles() {
        return Arrays.asList(
                "Java Programming",
                "Spring Boot in Action",
                "Data Structures",
                "Cloud Computing"
        );
    }

    // 5. Get book by ID
    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {
        return new Book(id, "Spring Boot Guide", "John Doe", 699.00);
    }

    // 6. Search book by title
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "You searched for the book titled: " + title;
    }

    // 7. Get author
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books written by author: " + name;
    }

    // 8. Add new book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    // 9. View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}