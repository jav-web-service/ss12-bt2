package com.example.courseapi.service;

import com.example.courseapi.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private static final Logger logger =
            LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();

    private Long nextId = 1L;

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(Long id) {

        Course course = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (course == null) {
            logger.warn("Không tìm thấy Course với id={}", id);
        }

        return course;
    }

    public Course createCourse(Course course) {

        course.setId(nextId++);
        courses.add(course);

        logger.info("Tạo mới Course thành công. id={}",
                course.getId());

        return course;
    }

    public Course updateCourse(Long id, Course updated) {

        Course course = getCourseById(id);

        if (course == null) {
            logger.warn("Không tìm thấy Course để cập nhật. id={}", id);
            return null;
        }

        course.setCourseName(updated.getCourseName());
        course.setInstructor(updated.getInstructor());
        course.setDurationHours(updated.getDurationHours());
        course.setFee(updated.getFee());

        logger.info("Cập nhật Course thành công. id={}", id);

        return course;
    }

    public boolean deleteCourse(Long id) {

        Course course = getCourseById(id);

        if (course == null) {
            logger.warn("Không tìm thấy Course để xóa. id={}", id);
            return false;
        }

        courses.remove(course);

        logger.info("Xóa Course thành công. id={}", id);

        return true;
    }
}