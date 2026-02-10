//package com.example.demo.optimized;
//
//import com.example.demo.dto.LoginRequest;
//import com.example.demo.service.JwtService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Map;
//
//@RestController
//@RequiredArgsConstructor
//@Slf4j
//public class AuthController {
//
//    private final JwtService jwtService;
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
//        log.info("Login attempt for user: {}", req.getUsername());
//
//        // TODO: Replace with proper user service and password encoder
//        if (!req.getUsername().equals("admin") ||
//            !req.getPassword().equals("1234")) {
//
//            log.warn("Invalid credentials for user: {}", req.getUsername());
//            return ResponseEntity
//                .status(HttpStatus.UNAUTHORIZED)
//                .body(Map.of(
//                    "error", "Invalid credentials",
//                    "status", 401
//                ));
//        }
//
//        String token = jwtService.generateToken(req.getUsername());
//
//        log.info("Login successful for user: {}", req.getUsername());
//        return ResponseEntity.ok(Map.of(
//            "token", token,
//            "type", "Bearer",
//            "expiresIn", 3600 // seconds
//        ));
//    }
//
//    @GetMapping("/dashboard")
//    public ResponseEntity<?> dashboard(HttpServletRequest request) {
//        String host = request.getServerName();
//        String username = request.getAttribute("username") != null
//            ? request.getAttribute("username").toString()
//            : "unknown";
//
//        log.info("Dashboard accessed by user: {} from host: {}", username, host);
//
//        return ResponseEntity.ok(Map.of(
//            "message", "Welcome to dashboard",
//            "host", host,
//            "user", username
//        ));
//    }
//
//    @GetMapping("/logout")
//    public ResponseEntity<?> logout() {
//        // JWT is stateless - client should discard token
//        // In production, consider implementing token blacklist
//
//        return ResponseEntity.ok(Map.of(
//            "message", "Logged out successfully",
//            "note", "Please discard your token on client side"
//        ));
//    }
//}