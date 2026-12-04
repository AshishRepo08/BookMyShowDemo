package com.example.BookMyShowDemo.mappers.impl;

import com.example.BookMyShowDemo.dtos.CreateUserRequestDto;
import com.example.BookMyShowDemo.dtos.CreateUserResponseDto;
import com.example.BookMyShowDemo.entity.MyUser;
import com.example.BookMyShowDemo.mappers.MyUserMapper;
import org.springframework.stereotype.Component;

@Component
public class MyUserMapperImpl implements MyUserMapper {

    @Override
    public MyUser fromUserRegistrationRequest(CreateUserRequestDto createUserRequestDto) {
        MyUser newlyCreatedUser = new MyUser(null, createUserRequestDto.getUsername(),
                createUserRequestDto.getPassword(),
                createUserRequestDto.getFirstName(),
                createUserRequestDto.getLastName(),
                createUserRequestDto.isActive()
        );
        return newlyCreatedUser;
    }

    @Override
    public CreateUserResponseDto toCreateUserResponseDto(MyUser myUser) {
        CreateUserResponseDto responseDto = new CreateUserResponseDto(
                myUser,
                "User successfully created"
        );
        return responseDto;
    }
}
