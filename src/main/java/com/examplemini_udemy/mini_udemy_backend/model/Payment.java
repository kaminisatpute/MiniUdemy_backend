package com.examplemini_udemy.mini_udemy_backend.model;

import jakarta.persistence.*;
import java.time.Instant;
import lombok.Data;

@Entity
@Data
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;
    private Long courseId;

    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String razorpaySignature;

    private double amount; // in actual currency (e.g., ₹)
    private String currency;
    private String status; // e.g., "CREATED", "CAPTURED", "FAILED"

    private Instant createdAt = Instant.now();

    // No need to manually write setter/getter because Lombok @Data does it
}
