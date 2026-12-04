package com.example.BookMyShowDemo.service;

import com.example.BookMyShowDemo.customExceptions.MovieNotFoundException;
import com.example.BookMyShowDemo.entity.Movie;
import com.example.BookMyShowDemo.repository.MovieRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MoviesService {

    private final MovieRespository movieRespository;

    public Movie createNewMovie(Movie newMovie) {
        Movie newlyCreatedMovie = movieRespository.save(newMovie);
        return newlyCreatedMovie;
    }

    public Movie findMovie(Long id) {
        return movieRespository.findById(id).orElseThrow(() -> new MovieNotFoundException("Movie with this id not found : " + id));
    }
}
