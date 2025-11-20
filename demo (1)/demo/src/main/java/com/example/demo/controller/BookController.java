package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.model.BookRegistry;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})

public class BookController {

    @Autowired
    BookService bookService;

    @GetMapping("books")
    public List<Book>availableBooks(){
        return bookService.availableBooks();

    }


    @GetMapping("books/enrolled")
    public List<BookRegistry>enrolledStudents(){
        return bookService.enrolledStdents();
    }

    @PostMapping("/books/register")
    public String enrollBook(@RequestParam("name") String name,
                             @RequestParam("emailId") String emailId,
                             @RequestParam("bookName") String bookName){
        bookService.enrollBook(name,emailId,bookName);
        return "Congratulation! "+name+",Enrollment Sucessful for "+bookName;

    }

}
