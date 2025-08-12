package com.example.student_course_api.service;

import com.example.student_course_api.dto.CourseDTO;
import com.example.student_course_api.entity.Course;
import com.example.student_course_api.exception.ResourceNotFoundException;
import com.example.student_course_api.mapper.CourseMapper;
import com.example.student_course_api.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService{

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public Page<CourseDTO> getAllCourses(Pageable pageable) {
        return courseRepository.findAll(pageable).map(courseMapper::toDto);
    }

    @Override
    public Course getCourseById(int id) {
        return courseRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Course not found with id: "+id));
    }

    @Override
    public Course updateCourse(Course course, int id) {
        Course curCourse = courseRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Course not found with id: "+id));

        curCourse.setName(course.getName());
        curCourse.setStudents(course.getStudents());

        return courseRepository.save(curCourse);
    }

    @Override
    public void deleteCourse(int id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Course not found with id: "+ id));

        courseRepository.delete(course);
    }


}
