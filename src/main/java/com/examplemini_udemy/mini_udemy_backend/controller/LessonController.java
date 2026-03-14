package com.examplemini_udemy.mini_udemy_backend.controller;

import com.examplemini_udemy.mini_udemy_backend.model.Lesson;
import com.examplemini_udemy.mini_udemy_backend.repository.LessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@CrossOrigin(origins = "http://localhost:3000") // ✅ React se request allow
@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    @Autowired
    private LessonRepository lessonRepository;

    // Update Lesson
    @PutMapping("/{id}")
    public ResponseEntity<Lesson> updateLesson(@PathVariable Long id, @RequestBody Lesson updatedLesson) {
        Optional<Lesson> lessonOpt = lessonRepository.findById(id);

        if (lessonOpt.isPresent()) {
            Lesson lesson = lessonOpt.get();
            lesson.setTitle(updatedLesson.getTitle());
            lesson.setContent(updatedLesson.getContent());
            lesson.setVideoUrl(updatedLesson.getVideoUrl());

            lessonRepository.save(lesson);
            return ResponseEntity.ok(lesson);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete Lesson
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLesson(@PathVariable Long id) {
        if (lessonRepository.existsById(id)) {
            lessonRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
