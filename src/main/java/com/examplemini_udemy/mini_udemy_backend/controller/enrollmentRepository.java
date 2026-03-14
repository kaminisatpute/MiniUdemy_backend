package com.examplemini_udemy.mini_udemy_backend.controller;

import com.examplemini_udemy.mini_udemy_backend.model.Enrollment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface enrollmentRepository extends JpaRepository<Enrollment, Long> {

    // Check if a student is already enrolled in a course
    boolean existsByCourseIdAndStudentId(Long courseId, Long studentId);

    List<Enrollment> findByStudentId(Long studentId);
}
