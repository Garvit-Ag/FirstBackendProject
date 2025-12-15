package com.LearnSpring.Controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.LearnSpring.Entity.Student;
import com.LearnSpring.Service.StudentLogic;
import com.LearnSpring.controller.StudentController;
import tools.jackson.databind.ObjectMapper;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentLogic studentLogic;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateStudentSuccessfully() throws Exception {

        // Arrange
        Student student = new Student(1, "Garvit", 22, null);

        when(studentLogic.processingData(student)).thenReturn(student);

        // Act & Assert
        mockMvc.perform(
                post("/newStudent")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student))
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.name").value("Garvit"))
        .andExpect(jsonPath("$.age").value(22));
    }
    
    @Test
    void shouldFailValidationWhenAgeIsLessThan18() throws Exception {

        Student student = new Student(1, "Kid", 15, null);

        mockMvc.perform(
                post("/newStudent")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student))
        )
        .andExpect(status().isBadRequest());
    }
}
