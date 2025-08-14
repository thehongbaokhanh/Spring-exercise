package com.example.springbootexercise.repository;

import com.example.springbootexercise.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBookRepository extends JpaRepository<Book, Long> {
    Iterable<Book> findByTitle(String title);
    Iterable<Book> findByAuthor(String author);
}
