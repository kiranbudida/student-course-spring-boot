package com.example.student_course_api.service;

import com.example.student_course_api.dto.StudentDTO;
import com.example.student_course_api.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {
    Student saveStudent(Student student);
    Page<StudentDTO> getAllStudents(Pageable pageable);
    Student getStudentById(int id);
    void deleteStudent(int id);
    Student updateStudent(Student student, int id);
}
