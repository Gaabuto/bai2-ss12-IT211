package com.example.bai2.service;


import com.example.bai2.model.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    private Long currentId = 1L;

    public List<Course> getAllCourses() {

        return courses;
    }

    public Course getCourseById(Long id) {

        Course course = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (course == null) {

            log.warn("Course not found with id: {}", id);
        }

        return course;
    }

    public Course createCourse(Course course) {

        course.setId(currentId++);

        courses.add(course);

        log.info("Created new course successfully: {}", course);

        return course;
    }

    public Course updateCourse(Long id, Course updatedCourse) {

        Course existingCourse = getCourseById(id);

        if (existingCourse == null) {

            return null;
        }

        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setInstructor(updatedCourse.getInstructor());
        existingCourse.setDurationHours(updatedCourse.getDurationHours());
        existingCourse.setFee(updatedCourse.getFee());

        log.info("Updated course successfully: {}", existingCourse);

        return existingCourse;
    }

    public boolean deleteCourse(Long id) {

        Course existingCourse = getCourseById(id);

        if (existingCourse == null) {

            return false;
        }

        courses.remove(existingCourse);

        return true;
    }

}
