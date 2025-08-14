package com.example.springbootexercise.service.blog;

import com.example.springbootexercise.model.Blog;
import com.example.springbootexercise.repository.IBlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BlogService implements IBlogService {
    @Autowired
    private IBlogRepository blogRepository;

    @Override
    public Iterable<Blog> findAll() {
        return blogRepository.findAll();
    }

    @Override
    public Optional<Blog> findById(Long id) {
        return blogRepository.findById(id);
    }

    @Override
    public Blog save(Blog blog) {
        return blogRepository.save(blog);
    }

    @Override
    public void delete(Long id) {
        blogRepository.deleteById(id);
    }

    @Override
    public Iterable<Blog> findByTitle(String title) {
        return blogRepository.findByTitle(title);
    }

    @Override
    public Iterable<Blog> findByAuthor(String author) {
        return blogRepository.findByAuthor(author);
    }
}
