package com.demo.mydemo.Infrastructure.web.controllers;

import org.springframework.web.bind.annotation.RestController;
import com.demo.mydemo.Infrastructure.repository.interfaces.IUserRepository;
import com.demo.mydemo.domain.dtos.UserDto;
import com.demo.mydemo.domain.mapper.UserMapper;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;


@RequiredArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {

    private final IUserRepository userRepository;
    private final UserMapper userMapper;

    @GetMapping
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
        .stream()
        .map(user -> userMapper.toUserDto(user))
            // user.getId(), 
            // user.getName(), 
            // user.getEmail()))
        .toList(); 
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {

        var user = userRepository.findById(id).orElse(null);

        if(user == null) {
            return ResponseEntity.notFound().build();
        }
        
        // var userDto = new UserDto(user.getId(), user.getName(), user.getEmail());
        return ResponseEntity.ok(userMapper.toUserDto(user));
    }
}
