package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.SystemUser;
import com.example.demo.security.JwtService;
import com.example.demo.service.SystemUserService;

import jakarta.validation.Valid;
@RequestMapping("/auth")
@RestController
public class SystemUserController {
    @Autowired
JwtService jwtService;

@Autowired
AuthenticationManager authenticationManager;

    private final SystemUserService systemUserService;
   
    public SystemUserController(SystemUserService systemUserService) {
        this.systemUserService = systemUserService;
    }
  

    @PostMapping("/geted")
    @PreAuthorize("hasROle('AdDMIN')")
    public SystemUser createUser(@Valid@RequestBody SystemUser user) {
        return systemUserService.createUser(user);
    }

@PostMapping("/register")
public ResponseEntity<?> register(@Valid @RequestBody SystemUser user) {
    System.out.println("RAW password from request: [" + user.getPassword() + "]");
    systemUserService.createUser(user); // createUser() already encodes the password

    Map<String, Object> response = new HashMap<>();
    response.put("message", "Registration successful");
    return ResponseEntity.ok(response);
}
    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody SystemUser user) {
    try {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()));

        String token = jwtService.generateToken(user.getUsername());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login Successful");
        response.put("token", token);

        return ResponseEntity.ok(response);

    }  catch (AuthenticationException e)  {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Invalid Username or Password");

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
}
    @GetMapping("/geted")
    public List<SystemUser> getAllUsers() {
        return systemUserService.getAllUsers();
    }

    @GetMapping("/geted/{id}")
    public SystemUser getUserById(@PathVariable Long id) {
        return systemUserService.getUserById(id);
    }

    @PutMapping("/geted/{id}")
    public SystemUser updateUser(@PathVariable Long id, @RequestBody SystemUser user) {
        return systemUserService.updateUser(id, user);
    }

    @DeleteMapping("/geted/{id}")
    public String deleteUser(@PathVariable Long id) {
        systemUserService.deleteUser(id);
        return "User deleted successfully with id: " + id;
    }
    public enum Role{
        ROLE_ADMIN;
        
    }
}