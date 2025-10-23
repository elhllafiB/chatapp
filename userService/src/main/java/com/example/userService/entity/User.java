package com.example.userService.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor @AllArgsConstructor @Builder
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    private String profileImgUrl;
    private String description;
    private LocalDateTime createdAt = LocalDateTime.now();

    private boolean enabled = false;
    private String activationCode;


    // 🔹 toString() utile pour déboguer
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", passwordHash='" + passwordHash + '\'' +
                ", profileImgUrl='" + profileImgUrl + '\'' +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                ", enabled=" + enabled +
                ", activationCode='" + activationCode + '\'' +
                '}';
    }
}
