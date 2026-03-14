package com.examplemini_udemy.mini_udemy_backend.controller;

import com.examplemini_udemy.mini_udemy_backend.model.User;
import com.examplemini_udemy.mini_udemy_backend.repository.UserRepository;
import com.examplemini_udemy.mini_udemy_backend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil; // ✅ Add JWT utility for token generation

    // ✅ Register new user
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        System.out.println("📌 Incoming User: " + user);
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    // ✅ Login and generate JWT token
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");

        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            // Password match check
            if (user.getPassword().equals(password)) {

                // ✅ Generate JWT token
                String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

                // ✅ Response data
                Map<String, Object> response = new HashMap<>();
                response.put("id", user.getId());
                response.put("name", user.getName());
                response.put("email", user.getEmail());
                response.put("role", user.getRole());
                response.put("token", token);

                return ResponseEntity.ok(response);
            }
        }

        return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
    }
}
