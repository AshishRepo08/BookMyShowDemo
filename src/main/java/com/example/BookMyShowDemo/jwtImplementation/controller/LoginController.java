package com.example.BookMyShowDemo.jwtImplementation.controller;

import com.example.BookMyShowDemo.jwtImplementation.dto.LoginDto;
import com.example.BookMyShowDemo.jwtImplementation.service.LoginService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jwt")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDto loginDto) {
        System.out.println(loginDto);
        return loginService.verify(loginDto);
    }

}
