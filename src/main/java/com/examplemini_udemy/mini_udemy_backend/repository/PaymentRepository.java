package com.examplemini_udemy.mini_udemy_backend.repository;

import com.examplemini_udemy.mini_udemy_backend.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
