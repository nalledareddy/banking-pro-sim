package com.example.bankingpro.controller;

import com.example.bankingpro.entity.User;
import com.example.bankingpro.security.JwtUtil;
import com.example.bankingpro.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, AuthenticationManager authManager, JwtUtil jwtUtil) {
        this.userService = userService;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String,String> body) {
        String username = body.get("username"); String password = body.get("password");
        if (username==null||password==null) return ResponseEntity.badRequest().body(Map.of("error","missing"));
        try {
            User u = userService.register(username, password);
            return ResponseEntity.ok(Map.of("username", u.getUsername()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(409).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body) {
        String username = body.get("username"); String password = body.get("password");
        if (username==null||password==null) return ResponseEntity.badRequest().body(Map.of("error","missing"));
        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
            String token = jwtUtil.generateToken(username);
            return ResponseEntity.ok(Map.of("token", token, "username", username));
        } catch (Exception e) {
            return ResponseEntity.status(401).body(Map.of("error","invalid_credentials"));
        }
    }
}
