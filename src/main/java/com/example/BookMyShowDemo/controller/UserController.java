package com.example.BookMyShowDemo.controller;

import com.example.BookMyShowDemo.dtos.CreateUserRequestDto;
import com.example.BookMyShowDemo.dtos.CreateUserResponseDto;
import com.example.BookMyShowDemo.entity.MyUser;
import com.example.BookMyShowDemo.service.UserRegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/myUser")
public class UserController {

    private final UserRegistrationService userRegistrationService;

    public UserController(UserRegistrationService userRegistrationService) {
        this.userRegistrationService = userRegistrationService;
    }

    @PostMapping("/register")
    public CreateUserResponseDto registerNewUser(@Valid @RequestBody CreateUserRequestDto createUserRequestDto) {
        return userRegistrationService.registerNewUser(createUserRequestDto);
    }
}
