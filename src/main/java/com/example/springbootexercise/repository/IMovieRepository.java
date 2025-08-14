package com.example.springbootexercise.repository;


import com.example.springbootexercise.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMovieRepository extends JpaRepository<Movie, Long> {
    Iterable<Movie> findByTitle(String title);
    Iterable<Movie> findByGenre(String genre);
}
