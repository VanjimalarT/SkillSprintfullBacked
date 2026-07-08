package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.SystemUser;
import com.example.demo.exception.SystemUserNotFoundException;
import com.example.demo.repository.SystemUserRepository;

@Service
public class SystemUserService {

    @Autowired
    SystemUserRepository systemUserRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    public List<SystemUser> getAllUsers() {
        return systemUserRepository.findAll();
    }

    public SystemUser getUserById(Long id) {
        return systemUserRepository.findById(id)
                .orElseThrow(() -> new SystemUserNotFoundException("SystemUserNotFoundException"));
    }

   public SystemUser createUser(SystemUser user) {
    if (systemUserRepository.findByUsername(user.getUsername()).isPresent()) {
        throw new IllegalArgumentException("Username already registered");
    }
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    return systemUserRepository.save(user);
}

    public SystemUser updateUser(Long id, SystemUser updatedUser) {
        SystemUser existing = systemUserRepository.findById(id)
                .orElseThrow(() -> new SystemUserNotFoundException("SystemUserNotFoundException"));
        existing.setUsername(updatedUser.getUsername());
        existing.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        existing.setRole(updatedUser.getRole());
        return systemUserRepository.save(existing);
    }

    public SystemUser getDelete(Long id) {
        SystemUser existing = systemUserRepository.findById(id)
                .orElseThrow(() -> new SystemUserNotFoundException("SystemUserNotFoundException"));
        systemUserRepository.delete(existing);
        return existing;
    }

    public void deleteUser(Long id) {
        SystemUser existing = systemUserRepository.findById(id)
                .orElseThrow(() -> new SystemUserNotFoundException("SystemUserNotFoundException"));
        systemUserRepository.delete(existing);
    }
}
