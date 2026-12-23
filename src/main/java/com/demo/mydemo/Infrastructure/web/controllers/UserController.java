package com.demo.mydemo.Infrastructure.web.controllers;

import org.springframework.web.bind.annotation.RestController;
import com.demo.mydemo.Infrastructure.repository.interfaces.IUserRepository;
import com.demo.mydemo.domain.entitties.User;

import lombok.AllArgsConstructor;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;


@AllArgsConstructor
@RestController
public class UserController {

    private final IUserRepository userRepository;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
