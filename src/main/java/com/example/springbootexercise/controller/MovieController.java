package com.example.springbootexercise.controller;

import com.example.springbootexercise.model.Classroom;
import com.example.springbootexercise.model.Movie;
import com.example.springbootexercise.service.movie.IMovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/movies")
public class MovieController {
    @Autowired
    private IMovieService movieService;

    @GetMapping("")
    public ResponseEntity<Iterable<Movie>> findAll() {
        List<Movie> movie = (List<Movie>) movieService.findAll();
        if (movie.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(movie, HttpStatus.OK);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Movie> findById(@PathVariable Long id) {
        Movie movie = movieService.findById(id).orElse(null);
        if (movie == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(movie, HttpStatus.OK);
        }
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<Iterable<Movie>> findByTitle(@PathVariable String title) {
        List<Movie> movie = (List<Movie>) movieService.findByTitle(title);
        if (movie.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(movie, HttpStatus.OK);
        }
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<Iterable<Movie>> findByGenre(@PathVariable String genre) {
        List<Movie> movie = (List<Movie>) movieService.findByGenre(genre);
        if (movie.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(movie, HttpStatus.OK);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<Movie> save(@RequestBody Movie movie) {
        return new ResponseEntity<>(movieService.save(movie), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Movie> update(@PathVariable Long id, @RequestBody Movie movie) {
        Optional<Movie> movieOptional = movieService.findById(id);
        if (!movieOptional.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        movie.setId(movieOptional.get().getId());
        return new ResponseEntity<>(movieService.save(movie), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Movie> delete(@PathVariable Long id) {
        movieService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
