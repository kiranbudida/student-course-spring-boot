package com.example.student_course_api.service;

import com.example.student_course_api.dto.StudentDTO;
import com.example.student_course_api.mapper.StudentMapper;
import com.example.student_course_api.entity.Student;
import com.example.student_course_api.exception.ResourceNotFoundException;
import com.example.student_course_api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Page<StudentDTO> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable).map(studentMapper::toDto);
    }

    @Override
    public Student getStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Student not found with id "+ id));
    }

    @Override
    public Student updateStudent(Student student, int id) {
        Student curStudent = studentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student not found with id "+ id));

        curStudent.setName(student.getName());
        curStudent.setCourses(student.getCourses());

        return studentRepository.save(curStudent);
    }

    @Override
    public void deleteStudent(int id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Student not found with id "+ id));

       studentRepository.delete(student);
    }
}
