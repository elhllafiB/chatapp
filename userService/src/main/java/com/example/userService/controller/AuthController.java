package com.example.userService.controller;

import com.example.userService.entity.User;
import com.example.userService.service.JwtService;
import com.example.userService.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    public AuthController(UserService userService, JwtService jwtService, AuthenticationManager authManager) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.authManager = authManager;
    }

    @GetMapping("/activate")
    public String activateAccount(@RequestParam String code) {
        boolean activated = userService.activateUser(code);
        if (activated) return "Compte activé avec succès !";
        return "Code invalide ou compte déjà activé.";
    }


    @PostMapping("/register")
    public String register(@RequestBody User user){
        User dbUser = userService.findByEmail(user.getEmail());
        userService.register(user);
        return "Inscription réussie ! \n veuillez consulter votre email pour activer votre compte";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){
        User dbUser = userService.findByEmail(user.getEmail());
        if (!dbUser.isEnabled()) {
            throw new RuntimeException("Le compte n'est pas activé !");
        }

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPasswordHash())
        );
        return jwtService.generateToken(user.getEmail());
    }





}