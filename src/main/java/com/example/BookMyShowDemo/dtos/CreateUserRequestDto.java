package com.example.BookMyShowDemo.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CreateUserRequestDto {

    @NotBlank(message = "username of the new user cannot be blank")
    @Size(min = 3, max = 20, message = "username must be between 3 and 20 character length")
    private String username;

    @Size(min = 5, max = 20, message = "password must be between 3 and 20 character length")
    private String password;

    @NotBlank(message = "first name should not be null")
    private String firstName;

    @NotBlank(message = "last name should not be null")
    private String lastName;


    private boolean isActive;
}
