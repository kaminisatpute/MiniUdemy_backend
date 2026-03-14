package com.examplemini_udemy.mini_udemy_backend.repository;

import com.examplemini_udemy.mini_udemy_backend.model.Course;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByInstructorId(Long instructorId);

}
