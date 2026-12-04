package com.example.BookMyShowDemo.dtos;

import com.example.BookMyShowDemo.entity.MyUser;

public record CreateUserResponseDto(
        MyUser myUser,
        String message
) {

}
