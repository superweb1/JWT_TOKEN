package com.anantixia.ixia.jwt.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/profile")
    public String getProfile(Authentication authentication) {
        return "Hello " + authentication.getName() +
                "! Your role: " + authentication.getAuthorities();
    }
}