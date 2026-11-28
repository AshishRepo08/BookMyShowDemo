package com.example.BookMyShowDemo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "movies_information")
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Long ticketLeft;
    private String venue;

    public Movie(String name, Long ticketLeft, String venue) {
        this.name = name;
        this.ticketLeft = ticketLeft;
        this.venue = venue;
    }
}
