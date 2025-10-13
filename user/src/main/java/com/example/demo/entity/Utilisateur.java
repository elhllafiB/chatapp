package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String username;
    private String email;
    private String passwordHash;
    private String profileImgUrl;
    private String description;
    private LocalDateTime createdAt = LocalDateTime.now();
    private boolean enabled = false;
    private String activationCode;



    // 🔹 Constructeur sans arguments
    public Utilisateur() {
    }

    // 🔹 Constructeur avec tous les champs
    public Utilisateur(Integer id, String username, String email, String passwordHash,
                       String profileImgUrl, String description,
                       LocalDateTime createdAt, boolean enabled, String activationCode) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.profileImgUrl = profileImgUrl;
        this.description = description;
        this.createdAt = createdAt;
        this.enabled = enabled;
        this.activationCode = activationCode;
    }

    // 🔹 Getters et Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getProfileImgUrl() {
        return profileImgUrl;
    }

    public void setProfileImgUrl(String profileImgUrl) {
        this.profileImgUrl = profileImgUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getActivationCode() {
        return activationCode;
    }

    public void setActivationCode(String activationCode) {
        this.activationCode = activationCode;
    }

    // 🔹 toString() utile pour déboguer
    @Override
    public String toString() {
        return "Utilisateur{" +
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
