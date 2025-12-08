package com.example.book_manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.book_manager.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book,Long>{

}