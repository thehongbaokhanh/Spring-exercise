package com.example.springbootexercise.service.book;

import com.example.springbootexercise.model.Book;
import com.example.springbootexercise.service.IGenerateService;


public interface IBookService extends IGenerateService<Book> {
    Iterable<Book> findByTitle(String title);

    Iterable<Book> findByAuthor(String author);
}
