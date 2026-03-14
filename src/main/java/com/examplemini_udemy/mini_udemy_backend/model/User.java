package com.examplemini_udemy.mini_udemy_backend.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    private String role;
    // User.java
    private String otp;

    private LocalDateTime otpExpiryTime;
    // STUDENT / INSTRUCTOR / ADMIN
}
