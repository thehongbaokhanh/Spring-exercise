package com.example.springbootexercise.controller;

import com.example.springbootexercise.model.Blog;
import com.example.springbootexercise.model.Product;
import com.example.springbootexercise.service.blog.IBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/blog")
public class BlogController {
    @Autowired
    private IBlogService blogService;
    @GetMapping("")
    public ResponseEntity<Iterable<Blog>> findAll() {
        List<Blog> blog = (List<Blog>) blogService.findAll();
        if (blog.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(blog, HttpStatus.OK);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Blog> findById(@PathVariable Long id) {
        Blog products = blogService.findById(id).orElse(null);
        if (products == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(products, HttpStatus.OK);
        }
    }

    @GetMapping("/author/{author}")
    public ResponseEntity<Iterable<Blog>> findByName(@PathVariable String author) {
        List <Blog> blog = (List<Blog>) blogService.findByAuthor(author);
        if (blog.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(blog, HttpStatus.OK);
        }
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<Iterable<Blog>> findBytitle(@PathVariable String title) {
        List <Blog> blog = (List<Blog>) blogService.findByTitle(title);
        if (blog.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(blog, HttpStatus.OK);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<Blog> save(@RequestBody Blog blog) {
        return new ResponseEntity<>(blogService.save(blog), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Blog> update(@PathVariable Long id, @RequestBody Blog blog) {
        Optional<Blog> blogOptional = blogService.findById(id);
        if (!blogOptional.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        blog.setPostId(blogOptional.get().getPostId());
        return new ResponseEntity<>(blogService.save(blog), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Blog> delete(@PathVariable Long id) {
        blogService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
