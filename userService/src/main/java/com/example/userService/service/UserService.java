package com.example.userService.service;

import com.example.userService.dto.UserRequestDTO;
import com.example.userService.entity.User;
import com.example.userService.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;


@Service
@Transactional
public class UserService {

    private final UserRepository userRepo;
    private final EmailService emailService;
    private final PasswordEncoder pwdEncoder;

    public UserService(UserRepository userRepo , PasswordEncoder pwdEncoder, EmailService emailService ){
        this.userRepo = userRepo;
        this.pwdEncoder = pwdEncoder;
        this.emailService = emailService;
    }

    public User register(User user){


        if(user.getEmail() == null || user.getPasswordHash() == null) {
            throw new RuntimeException("Les champs Email et Password ne peuvent pas être vide");
        }
        if((!user.getEmail().contains("@")) || (!user.getEmail().contains("."))){
            throw new RuntimeException("La format de l'email est invalide ex : soukayna@gmail.com");
        }
        Optional<User> userOptional = this.userRepo.findByEmail(user.getEmail());

        if(userOptional.isPresent()){
            throw new RuntimeException("Un utilisateur avec cet email existe déja!");
        }

        user.setPasswordHash(pwdEncoder.encode(user.getPasswordHash()));
        user.setActivationCode(UUID.randomUUID().toString());
        user.setEnabled(false);

        User savedUser = userRepo.save(user);

        emailService.sendActivationEmail(savedUser);
        return savedUser;
    }

    public boolean activateUser(String code) {
        Optional<User> userOptional = userRepo.findByActivationCode(code);
        if (userOptional.isEmpty()) return false;

        User user = userOptional.get();
        if (user.isEnabled()) return false;

        user.setEnabled(true);
        user.setActivationCode(null); // on supprime le code après activation
        userRepo.save(user);
        return true;
    }


    public User findByEmail(String email) {
        return userRepo.findByEmail(email).orElse(null);
    }


    public User updateProfile(Long userId, UserRequestDTO newData) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setDescription(newData.getDescription());
        user.setProfileImgUrl(newData.getProfileImgUrl());

        return userRepo.save(user);
    }


    public Optional<User> getProfile(Long userId) {
        return userRepo.findById(userId);
    }

}
