package com.example.courseapi.controller;

import com.example.courseapi.model.Course;
import com.example.courseapi.service.CourseService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private static final Logger logger =
            LoggerFactory.getLogger(CourseController.class);

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAllCourses() {

        logger.info("GET /api/courses");

        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {

        logger.info("GET /api/courses/{}", id);

        try {

            Course course =
                    courseService.getCourseById(id);

            if (course == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(course);

        } catch (RuntimeException e) {

            logger.error(
                    "Lỗi khi lấy Course id={}",
                    id,
                    e);

            throw e;
        }
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(
            @RequestBody Course course) {

        logger.info("POST /api/courses");

        Course created =
                courseService.createCourse(course);

        return ResponseEntity.status(201)
                .body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody Course course) {

        logger.info("PUT /api/courses/{}", id);

        Course updated =
                courseService.updateCourse(id, course);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(
            @PathVariable Long id) {

        logger.info("DELETE /api/courses/{}", id);

        boolean deleted =
                courseService.deleteCourse(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}