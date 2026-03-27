package com.cultiv.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JwtAuthenticationResponse {
    private String token;
    private String type = "Bearer";
    private String username;
    private String userId;
    private String role;
    private String email;
    private String message;
    private boolean success;

    public JwtAuthenticationResponse(String token, String username, String userId, String role, String message, boolean success) {
        this.token = token;
        this.username = username;
        this.userId = userId;
        this.role = role;
        this.message = message;
        this.success = success;
    }
}

