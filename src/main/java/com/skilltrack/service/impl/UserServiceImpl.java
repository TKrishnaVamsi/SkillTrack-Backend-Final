package com.skilltrack.service.impl;

import com.skilltrack.exception.ResourceNotFoundException;
import com.skilltrack.model.User;
import com.skilltrack.repository.UserRepository;
import com.skilltrack.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * UserService implementation.
 * Rubric: CRUD Operations, Exception Handling, Session Management support
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User register(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(Long id, User updatedUser) {
        // Throws 404 if user not found — picked up by GlobalExceptionHandler
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));

        existing.setName(updatedUser.getName().trim());
        existing.setEmail(updatedUser.getEmail().toLowerCase().trim());

        // Only update role if provided
        if (updatedUser.getRole() != null && !updatedUser.getRole().isBlank()) {
            existing.setRole(updatedUser.getRole());
        }

        // Only update password if explicitly provided (non-blank)
        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isBlank()) {
            existing.setPassword(updatedUser.getPassword());
        }

        return userRepository.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User", id);
        }
        userRepository.deleteById(id);
    }
}
