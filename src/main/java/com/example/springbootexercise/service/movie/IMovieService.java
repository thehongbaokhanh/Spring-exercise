package com.example.springbootexercise.service.movie;

import com.example.springbootexercise.model.Movie;
import com.example.springbootexercise.service.IGenerateService;

public interface IMovieService extends IGenerateService<Movie> {
    Iterable<Movie> findByTitle(String title);
    Iterable<Movie> findByGenre(String genre);
}
