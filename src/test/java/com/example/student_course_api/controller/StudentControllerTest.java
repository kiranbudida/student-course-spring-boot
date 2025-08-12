package com.example.student_course_api.controller;

import com.example.student_course_api.dto.CourseDTO;
import com.example.student_course_api.dto.StudentDTO;
import com.example.student_course_api.entity.Course;
import com.example.student_course_api.entity.Student;
import com.example.student_course_api.service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateStudent() throws Exception {
        Set<Course> courses = new HashSet<>();
        courses.add(new Course(1, "Maths", new HashSet<>()));

        Student student = new Student(1, "John", courses);

        when(studentService.saveStudent(any(Student.class))).thenReturn(student);

        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(student)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("John"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testGetAllStudents() throws Exception {
        Set<CourseDTO> courses = new HashSet<>();
        courses.add(new CourseDTO(1, "Math", new HashSet<>()));

        StudentDTO student1 = new StudentDTO(1, "John", courses);
        StudentDTO student2 = new StudentDTO(2, "James", courses);

        Page<StudentDTO> studentPage = new PageImpl<>(List.of(student1, student2));

        when(studentService.getAllStudents(any(Pageable.class))).thenReturn(studentPage);

        mockMvc.perform(get("/api/students")
                        .param("page", "0")
                        .param("size",  "10")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].name").value("John"))
                .andExpect(jsonPath("$.content[1].name").value("James"))
                .andExpect(jsonPath("$.totalElements").value(2));
    }
}
