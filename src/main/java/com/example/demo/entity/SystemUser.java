package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

@Entity

public class SystemUser {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
     @NotNull(message = "username must not be null")
     @Column(unique = true, nullable = false)
    private String username;
 @NotNull(message = "password must not be null")
    private String password;
 @NotNull(message = "role must not be null")
    private String role; // LEARNER, LINGUIST, ADMIN

    public SystemUser() {
    }

    public SystemUser(Long id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
