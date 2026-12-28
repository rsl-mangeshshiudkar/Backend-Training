package com.example.GraphQL.Controller;

import com.example.GraphQL.Service.AuthService;
import com.example.GraphQL.model.AuthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @MutationMapping
    public String register(
            @Argument String email,
            @Argument String password) {

        return authService.register(email, password);
    }

    @MutationMapping
    public AuthResponse login(
            @Argument String email,
            @Argument String password) {

        return authService.login(email, password);
    }
}