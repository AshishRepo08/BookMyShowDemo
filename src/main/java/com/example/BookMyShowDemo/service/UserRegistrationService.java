package com.example.BookMyShowDemo.service;

import com.example.BookMyShowDemo.entity.MyUser;
import com.example.BookMyShowDemo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserRegistrationService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public MyUser registerNewUser(MyUser myUser) {
        System.out.println("Service Method Input: " + myUser);
        myUser.setPassword(passwordEncoder.encode(myUser.getPassword()));
        MyUser newRegisteredUser = userRepository.save(myUser);
        System.out.println("Service Method Return: " + newRegisteredUser);
        return newRegisteredUser;
    }

}
