package com.example.userService;

import com.example.userService.entity.User;
import com.example.userService.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UserServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(UserServiceApplication.class, args);
	}

//	@Bean
//	CommandLineRunner start(UserService userService){
//		return args -> {
//			try {
//				User newUser = User.builder()
//						.username("SoukaynaFR")
//						.email("soukaynafr@gmail.com")
//						.passwordHash("Soukaynapwd") // mot de passe en clair
//						.profileImgUrl("")
//						.description("")
//						.build();
//
//				User registeredUser = userService.register(newUser);
//				System.out.println("Utilisateur enregistré : " + registeredUser);
//
//			} catch (RuntimeException e) {
//				System.err.println("Erreur lors de l'inscription : " + e.getMessage());
//			}
//		};
//	}

}
