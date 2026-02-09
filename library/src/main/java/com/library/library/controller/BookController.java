package com.library.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.library.library.model.Book;
import com.library.library.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public Book addBook(@RequestBody Book b) {
        return service.saveBook(b);
    }

    @GetMapping
    public List<Book> getBooks() {
        return service.getAllBooks();
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteBook(id);
        return "Deleted";
    }


    @GetMapping("/{id}")
    public Book getOne(@PathVariable Long id) {
        return service.getBook(id);
    }
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book b) {
        b.setId(id);
        return service.saveBook(b);
    }
    
    @GetMapping("/search")
    public List<Book> search(@RequestParam String title) {
        return service.searchByTitle(title);
    }



}
