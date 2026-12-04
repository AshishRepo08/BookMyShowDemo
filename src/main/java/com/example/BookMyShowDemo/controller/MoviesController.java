package com.example.BookMyShowDemo.controller;

import com.example.BookMyShowDemo.entity.Movie;
import com.example.BookMyShowDemo.service.MoviesService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
public class MoviesController {

    private final MoviesService moviesService;

    public MoviesController(MoviesService moviesService) {
        this.moviesService = moviesService;
    }

    @GetMapping
    public String welcomeToMovies() {
        return "Welcome To Movies";
    }

    @PostMapping("/create")
    public Movie createNewMovie(@RequestBody Movie newMovie) {
        Movie newlyCreatedMovie = moviesService.createNewMovie(newMovie);
        return newlyCreatedMovie;
    }

    @GetMapping("/{id}")
    public Movie findMovie(@PathVariable Long id) {
        Movie movie = moviesService.findMovie(id);
        return movie;
    }
}
