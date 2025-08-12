package com.example.student_course_api.mapper;

import com.example.student_course_api.dto.StudentDTO;
import com.example.student_course_api.entity.Student;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentDTO toDto(Student student);
    Student toEntity(StudentDTO dto);
}
