package com.example.jwt_auth;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class AuthController {
    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) { this.jwtUtil = jwtUtil; }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        if ("admin".equals(username) && "admin123".equals(password))
            return ResponseEntity.ok(Map.of("token", jwtUtil.generateToken(username, "ADMIN")));
        else if ("user".equals(username) && "user123".equals(password))
            return ResponseEntity.ok(Map.of("token", jwtUtil.generateToken(username, "USER")));
        return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
    }

    @GetMapping("/public")
    public String publicEndpoint() { return "This is public!"; }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminOnly() { return "Hello Admin!"; }

    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public String userOnly() { return "Hello User!"; }
}
