package com.library.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library.model.Book;
import com.library.library.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    public Book saveBook(Book b) {
        return repo.save(b);
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public void deleteBook(Long id) {
        repo.deleteById(id);
    }
    
    public Book getBook(Long id) {
        return repo.findById(id).orElse(null);
    }
    
    public List<Book> searchByTitle(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }


    

    
}
