package com.example.GraphQL.model;

public record AuthResponse(
        String token,
        String email
) {
}
