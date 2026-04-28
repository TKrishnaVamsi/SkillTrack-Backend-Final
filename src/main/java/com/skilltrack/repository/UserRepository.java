package com.skilltrack.repository;

import com.skilltrack.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * User repository.
 * Rubric: CRUD Operations, Authentication support
 */
public interface UserRepository extends JpaRepository<User, Long> {

    // Used for login credential check
    List<User> findByEmailAndPassword(String email, String password);

    // Used for duplicate email check on register
    Optional<User> findByEmailIgnoreCase(String email);

    // Check if an email is already registered
    boolean existsByEmailIgnoreCase(String email);
}
