package com.examplemini_udemy.mini_udemy_backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.examplemini_udemy.mini_udemy_backend.dto.RegisterRequestDTO;
import com.examplemini_udemy.mini_udemy_backend.dto.UserDTO;
import com.examplemini_udemy.mini_udemy_backend.model.User;
import com.examplemini_udemy.mini_udemy_backend.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDTO register(RegisterRequestDTO req) {
        userRepository.findByEmail(req.getEmail()).ifPresent(u -> {
            throw new RuntimeException("Email already registered!");
        });

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword())); // password hash
        user.setRole(req.getRole() == null ? "STUDENT" : req.getRole());

        User saved = userRepository.save(user);

        return new UserDTO(saved.getId(), saved.getName(), saved.getEmail(), saved.getRole());
    }
}
