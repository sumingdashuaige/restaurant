package com.restaurant.controller;

import com.restaurant.dto.LoginRequest;
import com.restaurant.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        return authService.login(req.getName(), req.getPassword())
                .map(e -> ResponseEntity.ok().body("OK"))
                .orElseGet(() -> ResponseEntity.status(401).body("Invalid credentials"));
    }
}
