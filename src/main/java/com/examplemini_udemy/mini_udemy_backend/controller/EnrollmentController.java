package com.examplemini_udemy.mini_udemy_backend.controller;

import com.examplemini_udemy.mini_udemy_backend.model.Enrollment;
import com.examplemini_udemy.mini_udemy_backend.model.Course;
import com.examplemini_udemy.mini_udemy_backend.model.User;
import com.examplemini_udemy.mini_udemy_backend.repository.CourseRepository;
import com.examplemini_udemy.mini_udemy_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private enrollmentRepository enrollmentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Enroll a student
    @PostMapping("/enroll")
    public ResponseEntity<String> enrollStudent(@RequestBody EnrollmentRequest request) {
        User student = userRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // 🔒 Prevent instructors from enrolling
        if ("INSTRUCTOR".equalsIgnoreCase(student.getRole())) {
            return ResponseEntity.badRequest().body("❌ Instructors cannot enroll in courses!");
        }

        boolean alreadyEnrolled = enrollmentRepository.existsByCourseIdAndStudentId(course.getId(), student.getId());
        if (alreadyEnrolled) {
            return ResponseEntity.badRequest().body("❌ Already enrolled in this course!");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollmentRepository.save(enrollment);

        return ResponseEntity.ok("✅ Successfully enrolled in " + course.getTitle());
    }

    // ✅ Check if student is enrolled
    @GetMapping("/check")
    public ResponseEntity<Boolean> checkEnrollment(
            @RequestParam Long studentId,
            @RequestParam Long courseId) {
        boolean enrolled = enrollmentRepository.existsByCourseIdAndStudentId(courseId, studentId);
        return ResponseEntity.ok(enrolled);
    }

    // ✅ Get all enrolled courses of a student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Enrollment>> getStudentEnrollments(@PathVariable Long studentId) {
        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
        return ResponseEntity.ok(enrollments);
    }

    // ✅ Helper class for enroll request
    public static class EnrollmentRequest {
        private Long studentId;
        private Long courseId;

        public Long getStudentId() {
            return studentId;
        }

        public void setStudentId(Long studentId) {
            this.studentId = studentId;
        }

        public Long getCourseId() {
            return courseId;
        }

        public void setCourseId(Long courseId) {
            this.courseId = courseId;
        }
    }
}
