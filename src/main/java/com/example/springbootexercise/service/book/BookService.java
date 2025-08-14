package com.example.springbootexercise.service.book;

import com.example.springbootexercise.model.Book;
import com.example.springbootexercise.repository.IBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookService implements IBookService {

    @Autowired
    private IBookRepository bookRepository;

    @Override
    public Iterable<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Iterable<Book> findByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    @Override
    public Iterable<Book> findByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }
}
