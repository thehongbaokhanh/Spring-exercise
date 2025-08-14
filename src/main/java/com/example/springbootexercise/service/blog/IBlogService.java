package com.example.springbootexercise.service.blog;

import com.example.springbootexercise.model.Blog;
import com.example.springbootexercise.service.IGenerateService;

import java.util.Optional;

public interface IBlogService extends IGenerateService<Blog> {
    Iterable<Blog> findByTitle(String title);
    Iterable<Blog> findByAuthor(String author);
}
