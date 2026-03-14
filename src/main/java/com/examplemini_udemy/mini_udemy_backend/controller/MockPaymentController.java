package com.examplemini_udemy.mini_udemy_backend.controller;

import com.examplemini_udemy.mini_udemy_backend.model.Course;
import com.examplemini_udemy.mini_udemy_backend.model.Enrollment;
import com.examplemini_udemy.mini_udemy_backend.model.Payment;
import com.examplemini_udemy.mini_udemy_backend.model.User;
import com.examplemini_udemy.mini_udemy_backend.repository.CourseRepository;
import com.examplemini_udemy.mini_udemy_backend.repository.PaymentRepository;
import com.examplemini_udemy.mini_udemy_backend.repository.UserRepository;
import com.identityx.clientSDK.repositories.EnrollmentRepository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "http://localhost:3000")
public class MockPaymentController {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final enrollmentRepository enrollmentRepository;
    private final PaymentRepository paymentRepository;

    public MockPaymentController(CourseRepository courseRepository,
            UserRepository userRepository,
            enrollmentRepository enrollmentRepository,
            PaymentRepository paymentRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.paymentRepository = paymentRepository;
    }

    @PostMapping("/mock-verify")
    public ResponseEntity<?> mockVerify(@RequestBody Map<String, Object> payload) {
        try {
            Long studentId = Long.valueOf(payload.get("studentId").toString());
            Long courseId = Long.valueOf(payload.get("courseId").toString());
            double amount = Double.parseDouble(payload.get("amount").toString());

            Payment payment = new Payment();
            payment.setStudentId(studentId);
            payment.setCourseId(courseId);
            payment.setAmount(amount);

            // ✅ Mock values set kar do (ab null nahi aayenge)
            payment.setCurrency("INR");
            payment.setRazorpayPaymentId("mock_payment_" + System.currentTimeMillis());
            payment.setRazorpaySignature("mock_signature_" + System.currentTimeMillis());
            payment.setRazorpayOrderId("mock_order_" + System.currentTimeMillis());
            payment.setStatus("SUCCESS");

            paymentRepository.save(payment);

            return ResponseEntity.ok(Map.of("status", "success", "message", "Payment saved successfully"));
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", ex.getMessage()));
        }
    }
}