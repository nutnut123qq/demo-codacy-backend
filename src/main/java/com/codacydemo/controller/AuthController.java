package com.codacydemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> credentials) {
        // Placeholder for authentication
        // In production, implement proper OAuth2 or JWT authentication
        return ResponseEntity.ok(Map.of("token", "demo-token", "message", "Login successful"));
    }

    @PostMapping("/validate")
    public ResponseEntity<Map<String, Boolean>> validateToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        boolean isValid = token != null && !token.isEmpty();
        return ResponseEntity.ok(Map.of("valid", isValid));
    }
}



