package com.example.BookMyShowDemo.service;

import com.example.BookMyShowDemo.dtos.CreateUserRequestDto;
import com.example.BookMyShowDemo.dtos.CreateUserResponseDto;
import com.example.BookMyShowDemo.entity.MyUser;
import com.example.BookMyShowDemo.mappers.MyUserMapper;
import com.example.BookMyShowDemo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final MyUserMapper myUserMapper;

    public UserRegistrationService(UserRepository userRepository, PasswordEncoder passwordEncoder, MyUserMapper myUserMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.myUserMapper = myUserMapper;
    }

    public CreateUserResponseDto registerNewUser(CreateUserRequestDto requestDto) {
        MyUser userSubmittedForRegistration = myUserMapper.fromUserRegistrationRequest(requestDto);

        System.out.println("Service Method Input: " + userSubmittedForRegistration);
        userSubmittedForRegistration.setPassword(passwordEncoder.encode(userSubmittedForRegistration.getPassword()));
        MyUser newRegisteredUser = userRepository.save(userSubmittedForRegistration);

        System.out.println("Service Method Return: " + newRegisteredUser);

        CreateUserResponseDto responseDto = myUserMapper.toCreateUserResponseDto(newRegisteredUser);

        return responseDto;
    }

}
