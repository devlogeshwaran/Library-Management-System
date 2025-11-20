package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.model.BookRegistry;
import com.example.demo.repository.BookRegistryRepo;
import com.example.demo.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    BookRepo bookRepo;
    @Autowired
    BookRegistryRepo bookRegistryRepo;

    public List<Book> availableBooks() {
        return bookRepo.findAll();

    }

    public List<BookRegistry> enrolledStdents() {
        return bookRegistryRepo.findAll();
    }

    public void enrollBook(String name, String emailId, String bookName) {
        BookRegistry bookRegistry=new BookRegistry(name,emailId,bookName);
        bookRegistryRepo.save(bookRegistry);
    }
}
