package com.example.student_course_api.service;

import com.example.student_course_api.dto.CourseDTO;
import com.example.student_course_api.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService {
    Course saveCourse(Course course);
    Page<CourseDTO> getAllCourses(Pageable pageable);
    Course getCourseById(int id);
    Course updateCourse(Course course, int id);
    void deleteCourse(int id);
}
