package com.example.BookMyShowDemo.controller;

import com.example.BookMyShowDemo.entity.MyUser;
import com.example.BookMyShowDemo.service.UserRegistrationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
public class UserController {

    private final UserRegistrationService userRegistrationService;

    public UserController(UserRegistrationService userRegistrationService) {
        this.userRegistrationService = userRegistrationService;
    }

    @PostMapping
    public MyUser registerNewUser(@RequestBody MyUser newUser) {
        return userRegistrationService.registerNewUser(newUser);
    }
}
