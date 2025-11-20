package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class BookRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String emailId;
    private String bookName;

    public BookRegistry(String name, String emailId, String bookName) {
        this.name = name;
        this.emailId = emailId;
        this.bookName = bookName;
    }

    public BookRegistry() {
    }
}
