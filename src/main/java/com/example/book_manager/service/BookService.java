package com.example.book_manager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.book_manager.exception.ResourceNotFoundException;
import com.example.book_manager.model.Book;
import com.example.book_manager.repository.BookRepository;

@Service
public class BookService{
    private final BookRepository repo;

    public BookService(BookRepository repo){
        this.repo = repo;
    }

    public List<Book> findAll(){
        return repo.findAll();
    }

    public Book findById(Long id){
        return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Book not found with id: " + id));
    }
    public Book create(Book book){
        book.setId(null);
        return repo.save(book);
    }
    public Book update(Long id, Book bookdetails){
        Book book = findById(id);
        book.setTitle(bookdetails.getTitle());
        book.setAuthor(bookdetails.getAuthor());
        book.setYearPublished(bookdetails.getYearPublished());
        return repo.save(book);
    }
    public void delete(Long id){
        Book book = findById(id);
        repo.delete(book);
    }
}