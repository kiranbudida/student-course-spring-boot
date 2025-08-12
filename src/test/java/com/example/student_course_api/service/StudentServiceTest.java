package com.example.student_course_api.service;

import com.example.student_course_api.dto.CourseDTO;
import com.example.student_course_api.dto.StudentDTO;
import com.example.student_course_api.entity.Course;
import com.example.student_course_api.entity.Student;
import com.example.student_course_api.mapper.StudentMapper;
import com.example.student_course_api.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {
    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    @Mock
    private StudentMapper studentMapper;

    @Test
    void testSaveStudent() {

        Set<Course> courses = new HashSet();
        courses.add(new Course(1,"Maths", new HashSet<>()));
        courses.add(new Course(2,"English", new HashSet<>()));
        courses.add(new Course(3,"Science", new HashSet<>()));

        Student student = new Student(1, "John", courses);

        when(studentRepository.save(any(Student.class))).thenReturn(student);

        Student savedStudent = studentService.saveStudent(student);

        assertEquals("John", savedStudent.getName());
        assertEquals(1, savedStudent.getId());
        assertEquals(3,savedStudent.getCourses().size());

        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void testGetAllStudents() {
        Set<Course> courses = new HashSet<>();
        courses.add(new Course(1, "Math", new HashSet<>()));
        courses.add(new Course(2, "Science", new HashSet<>()));

        Student student1 = new Student(1, "John", courses);
        Student student2 = new Student(2, "Jena", courses);

        Page<Student> studentPage = new PageImpl<>(List.of(student1, student2));

        Set<CourseDTO> courseDto = new HashSet<>();
        courseDto.add(new CourseDTO(1, "Math", new HashSet<>()));
        courseDto.add(new CourseDTO(2, "Science", new HashSet<>()));

        when(studentRepository.findAll(any(Pageable.class))).thenReturn(studentPage);
        when(studentMapper.toDto(student1)).thenReturn(new StudentDTO(1, "John", courseDto));
        when(studentMapper.toDto(student2)).thenReturn(new StudentDTO(2, "Jena", courseDto));

        //Act
        Pageable pageable = PageRequest.of(0,10);
        Page<StudentDTO> result = studentService.getAllStudents(pageable);

        //Assert
        assertNotNull(result);
        assertEquals(2, result.getContent().size());
        assertEquals("John", result.getContent().get(0).getName());
        assertEquals("Jena", result.getContent().get(1).getName());

        //Verify
        verify(studentRepository, times(1))
                .findAll(any(Pageable.class));
        verify(studentMapper, times(1)).toDto(student1);
        verify(studentMapper, times(1)).toDto(student2);
    }
}
