package com.example.springbootexercise.service.movie;

import com.example.springbootexercise.model.Movie;
import com.example.springbootexercise.repository.IMovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MovieService implements IMovieService {
    @Autowired
    private IMovieRepository movieRepository;

    @Override
    public Iterable<Movie> findAll() {
        return movieRepository.findAll();
    }

    @Override
    public Optional<Movie> findById(Long id) {
        return movieRepository.findById(id);
    }

    @Override
    public Movie save(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public void delete(Long id) {
        movieRepository.deleteById(id);
    }

    @Override
    public Iterable<Movie> findByTitle(String title) {
        return movieRepository.findByTitle(title);
    }

    @Override
    public Iterable<Movie> findByGenre(String genre) {
        return movieRepository.findByGenre(genre);
    }
}
