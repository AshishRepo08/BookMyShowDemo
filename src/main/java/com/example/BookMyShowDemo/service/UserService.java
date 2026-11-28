package com.example.BookMyShowDemo.service;

import com.example.BookMyShowDemo.entity.MyUser;
import com.example.BookMyShowDemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        MyUser loggedInUser = userRepository.findByUsername(username);
        if (loggedInUser != null) {
            return loggedInUser;
        }
        else {
            System.out.println("No User found with the username : By Print Statement : " + username);
            throw new UsernameNotFoundException("No User found with the username : " + username);
        }
    }
}
