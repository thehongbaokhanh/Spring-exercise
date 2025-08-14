package com.example.springbootexercise.repository;

import com.example.springbootexercise.model.Blog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IBlogRepository extends JpaRepository<Blog, Long> {
    Iterable<Blog> findByTitle(String title);
    Iterable<Blog> findByAuthor(String author);
}
