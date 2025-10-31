package com.sprint1.dto;

/**
 * DTO para receber o corpo da requisição de login.
 */
public class LoginRequest {
    private String username;
    private String password;

    // Construtor padrão (necessário para Jackson/JSON)
    public LoginRequest() {}

    // Getters e Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
