package com.example.BookMyShowDemo.mappers;

import com.example.BookMyShowDemo.dtos.CreateUserRequestDto;
import com.example.BookMyShowDemo.dtos.CreateUserResponseDto;
import com.example.BookMyShowDemo.entity.MyUser;

public interface MyUserMapper {
    MyUser fromUserRegistrationRequest(CreateUserRequestDto createUserRequestDto);
    CreateUserResponseDto toCreateUserResponseDto(MyUser myUser);
}
