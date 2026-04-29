package com.anantixia.ixia.jwt.service;

import com.anantixia.ixia.jwt.entity.User;
import com.anantixia.ixia.jwt.model.AuthResponse;
import com.anantixia.ixia.jwt.model.LoginRequest;
import com.anantixia.ixia.jwt.model.RegisterRequest;
import com.anantixia.ixia.jwt.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;

    // REGISTER: hash password and save user, return JWT
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        var user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(User.Role.ROLE_USER)
                .build();

        userRepository.save(user);

        var userDetails = userDetailsService.loadUserByUsername(user.getEmail());
        var token = jwtService.generateToken(userDetails);
        return new AuthResponse(token, "Registration successful");
    }

    // LOGIN: Spring Security verifies password, then issue JWT
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()
                )
        );
        var userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        var token = jwtService.generateToken(userDetails);
        return new AuthResponse(token, "Login successful");
    }
}