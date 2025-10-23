package com.example.userService.controller;

import com.example.userService.dto.UserRequestDTO;
import com.example.userService.dto.UserResponseDTO;
import com.example.userService.entity.User;
import com.example.userService.mapper.UserMapper;
import com.example.userService.repository.UserRepository;
import com.example.userService.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController

@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService =  userService;
        this.userRepository = userRepository;
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateProfile(@PathVariable long id , @RequestBody UserRequestDTO newUser){
        User user =  userService.updateProfile(id ,newUser);
        return ResponseEntity.ok(UserMapper.toResponseDTO(user));
    }


//    @GetMapping("/{id}")
//    public Optional<User> getProfile(@PathVariable long id){
//        return userService.getProfile(id);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getProfile(@PathVariable long id){
        Optional<User> userOptional = userService.getProfile(id);
        return userOptional
                .map(user -> ResponseEntity.ok(UserMapper.toResponseDTO(user)))
                .orElseGet(() -> ResponseEntity.notFound().build());


    }

    @GetMapping("/{id}/exists")
    public Boolean userExists(@PathVariable Long id) {
        return userRepository.existsById(id);
    }

}

