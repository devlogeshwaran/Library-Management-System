package com.example.demo.repository;

import com.example.demo.model.BookRegistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRegistryRepo extends JpaRepository<BookRegistry,Integer> {

}
