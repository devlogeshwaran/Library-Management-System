package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Book {
    @Id
    private String bookId;
    private String bookName;
    private String author;
    private int checkoutInWeeks;
}
