package com.example.student_course_api.mapper;

import com.example.student_course_api.dto.CourseDTO;
import com.example.student_course_api.entity.Course;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    CourseDTO toDto(Course course);
    Course toEntity(CourseDTO dto);
}
