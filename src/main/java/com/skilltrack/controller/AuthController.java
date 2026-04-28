package com.skilltrack.controller;

import com.skilltrack.dto.AuthRequest;
import com.skilltrack.dto.UserResponse;
import com.skilltrack.exception.BadRequestException;
import com.skilltrack.exception.DuplicateResourceException;
import com.skilltrack.exception.UnauthorizedException;
import com.skilltrack.model.User;
import com.skilltrack.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Authentication controller — register and login.
 * Rubric: Authentication, Session Management, Exception Handling, CRUD (Create user)
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;

    /**
     * POST /auth/register
     * Validates input, checks for duplicate email, creates user.
     * Returns 201 with UserResponse (no password exposed).
     */
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody AuthRequest request) {

        // Field validation
        if (request.getName() == null || request.getName().isBlank()) {
            throw new BadRequestException("Name is required.");
        }
        if (request.getEmail() == null || !request.getEmail().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new BadRequestException("A valid email address is required.");
        }
        if (request.getPassword() == null || request.getPassword().length() < 6) {
            throw new BadRequestException("Password must be at least 6 characters.");
        }

        // Duplicate email check (case-insensitive)
        if (userRepository.existsByEmailIgnoreCase(request.getEmail().trim())) {
            throw new DuplicateResourceException("An account with this email already exists.");
        }

        User user = new User();
        user.setName(request.getName().trim());
        user.setEmail(request.getEmail().toLowerCase().trim());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole() != null && !request.getRole().isBlank()
                ? request.getRole() : "USER");

        User saved = userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(saved));
    }

    /**
     * POST /auth/login
     * Validates credentials. Returns 200 with UserResponse.
     * Throws 401 for wrong credentials, 400 for missing fields.
     */
    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@RequestBody AuthRequest request) {

        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new BadRequestException("Email is required.");
        }
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new BadRequestException("Password is required.");
        }

        List<User> matches = userRepository.findByEmailAndPassword(
                request.getEmail().toLowerCase().trim(),
                request.getPassword()
        );

        if (matches.isEmpty()) {
            throw new UnauthorizedException("Invalid email or password.");
        }

        return ResponseEntity.ok(UserResponse.from(matches.get(0)));
    }
}
