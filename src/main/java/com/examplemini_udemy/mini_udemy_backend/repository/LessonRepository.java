package com.examplemini_udemy.mini_udemy_backend.repository;

import com.examplemini_udemy.mini_udemy_backend.model.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
}
