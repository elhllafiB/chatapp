package org.example.message.model;

public class Utilisateur {


    private Integer id;

    private String username;
    private String email;



    // 🔹 GETTERS
    public Integer getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    // 🔹 SETTERS
    public void setId(Integer id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
