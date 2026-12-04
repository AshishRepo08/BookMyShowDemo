package com.example.BookMyShowDemo.repository;

import com.example.BookMyShowDemo.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRespository extends JpaRepository<Movie, Long> {
}
