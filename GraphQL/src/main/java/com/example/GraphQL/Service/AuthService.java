package com.example.GraphQL.Service;

import com.example.GraphQL.Repository.UserRepository;
import com.example.GraphQL.Security.JwtService;
import com.example.GraphQL.model.AuthResponse;
import com.example.GraphQL.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    public String register(String email, String password) {

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException(
                    "Email already registered");
        }

        User user = new User();

        user.setEmail(email);

        user.setPassword(
                passwordEncoder.encode(password)
        );

        userRepository.save(user);

        return "User registered successfully";
    }

    public AuthResponse login(
            String email,
            String password) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        email,
                        password
                )
        );

        String token = jwtService.generateToken(email);

        return new AuthResponse(token, email);
    }
}
