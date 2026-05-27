package com.example.bai2.controller;

import com.example.bai2.model.Course;
import com.example.bai2.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@Slf4j
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {

        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<?> getAllCourses() {

        log.info("Request GET /api/courses");

        try {

            List<Course> courses = courseService.getAllCourses();

            return ResponseEntity.ok(courses);

        } catch (RuntimeException e) {

            log.error("Error in getAllCourses: {}", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Internal Server Error");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {

        log.info("Request GET /api/courses/{}", id);

        try {

            Course course = courseService.getCourseById(id);

            if (course == null) {

                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Course not found");
            }

            return ResponseEntity.ok(course);

        } catch (RuntimeException e) {

            log.error("Error in getCourseById: {}", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Internal Server Error");
        }
    }

    @PostMapping
    public ResponseEntity<?> createCourse(
            @RequestBody Course course
    ) {

        log.info("Request POST /api/courses");

        try {

            Course createdCourse = courseService.createCourse(course);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(createdCourse);

        } catch (RuntimeException e) {

            log.error("Error in createCourse: {}", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Internal Server Error");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody Course course
    ) {

        log.info("Request PUT /api/courses/{}", id);

        try {

            Course updatedCourse =
                    courseService.updateCourse(id, course);

            if (updatedCourse == null) {

                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Course not found");
            }

            return ResponseEntity.ok(updatedCourse);

        } catch (RuntimeException e) {

            log.error("Error in updateCourse: {}", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Internal Server Error");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(
            @PathVariable Long id
    ) {

        log.info("Request DELETE /api/courses/{}", id);

        try {

            boolean deleted = courseService.deleteCourse(id);

            if (!deleted) {

                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Course not found");
            }

            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {

            log.error("Error in deleteCourse: {}", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Internal Server Error");
        }
    }

}