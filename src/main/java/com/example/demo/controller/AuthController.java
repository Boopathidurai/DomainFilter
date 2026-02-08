package com.example.demo.controller;

import com.example.demo.LoginRequest;
import com.example.demo.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest req) {

        if (!req.getUsername().equals("admin") ||
            !req.getPassword().equals("1234")) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(req.getUsername());

        return Map.of("token", token);
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpServletRequest request) {
        return "Dashboard allowed on host: " + request.getServerName();
    }

    @GetMapping("/logout")
    public String logout() {
        return "Logged out (JWT is stateless)";
    }
}
