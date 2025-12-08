package com.example.book_manager.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.book_manager.model.Book;
import com.example.book_manager.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService svc;

    public BookController(BookService svc){
        this.svc = svc;
    }

    @GetMapping
    public List<Book> getAll(){
        return svc.findAll();
    }
    @GetMapping("/{id}")
    public Book getOne(@PathVariable Long id){
        return svc.findById(id);
    }
    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book){
        Book saved = svc.create(book);
        return ResponseEntity.created(URI.create("/books"+saved.getId())).body(saved);
    }
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book book){
        return svc.update(id,book);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }
}