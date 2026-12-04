package com.example.BookMyShowDemo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/bookmyshow")
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome To Book My Show";
    }

    @GetMapping("/book")
    public String bookTickets(Authentication authentication) {
        System.out.println(Map.of("username", authentication.getName(), "authorities", authentication.getAuthorities(), "authenticated", authentication.isAuthenticated()));
        return "User now logged in : "  + authentication.getName() ;
    }
}
