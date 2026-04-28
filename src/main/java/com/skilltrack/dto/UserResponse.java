package com.skilltrack.dto;

import com.skilltrack.model.User;

/**
 * Safe user response that never exposes the password field.
 */
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private String role;

    public UserResponse() {}

    public static UserResponse from(User user) {
        UserResponse dto = new UserResponse();
        dto.id = user.getId();
        dto.name = user.getName();
        dto.email = user.getEmail();
        dto.role = user.getRole();
        return dto;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
}
