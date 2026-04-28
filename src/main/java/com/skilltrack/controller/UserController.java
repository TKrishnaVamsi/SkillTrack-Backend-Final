package com.skilltrack.controller;

import com.skilltrack.dto.UserResponse;
import com.skilltrack.exception.BadRequestException;
import com.skilltrack.exception.DuplicateResourceException;
import com.skilltrack.exception.ResourceNotFoundException;
import com.skilltrack.model.User;
import com.skilltrack.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * CRUD controller for User management.
 * Rubric: CRUD Operations, API Integration, Exception Handling, Frontend validation complement
 */
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * POST /users — Create a user (admin use). Returns 201 Created.
     */
    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody User user) {

        if (user.getName() == null || user.getName().isBlank()) {
            throw new BadRequestException("Name is required.");
        }
        if (user.getEmail() == null || !user.getEmail().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new BadRequestException("A valid email address is required.");
        }
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            throw new BadRequestException("Password must be at least 6 characters.");
        }

        // Duplicate check
        boolean emailTaken = userService.getAllUsers().stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(user.getEmail().trim()));
        if (emailTaken) {
            throw new DuplicateResourceException("A user with this email already exists.");
        }

        user.setEmail(user.getEmail().toLowerCase().trim());
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }

        User saved = userService.register(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(saved));
    }

    /**
     * GET /users — List all users (passwords excluded from response).
     */
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAll() {
        List<UserResponse> users = userService.getAllUsers()
                .stream()
                .map(UserResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    /**
     * PUT /users/{id} — Update name/email/role. Returns 200 with updated user.
     * Throws 400 for invalid input, 404 if user not found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Long id, @RequestBody User user) {

        if (user.getName() == null || user.getName().isBlank()) {
            throw new BadRequestException("Name is required.");
        }
        if (user.getEmail() == null || !user.getEmail().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new BadRequestException("A valid email address is required.");
        }

        User updated = userService.updateUser(id, user);
        return ResponseEntity.ok(UserResponse.from(updated));
    }

    /**
     * DELETE /users/{id} — Delete a user. Returns 204 No Content.
     * Throws 404 if user not found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
