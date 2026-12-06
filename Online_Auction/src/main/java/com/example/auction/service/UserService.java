package com.example.auction.service;

import com.example.auction.dto.RegisterRequest;
import com.example.auction.entity.User;
import com.example.auction.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserService {

    private final UserRepository repository;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User register(RegisterRequest request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole("USER");

        return repository.save(user);
    }

    public User getUser(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("User not found"));
    }
}
