package com.LearnSpring.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.LearnSpring.Entity.Student;
import com.LearnSpring.repository.StudentRepository;

@ExtendWith(MockitoExtension.class)
class StudentLogicTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentLogic studentLogic;

    @Test
    void testProcessingData() {

        // Arrange (given)
        Student student = new Student(1,"Garvit",22,null);

        when(studentRepository.save(student)).thenReturn(student);

        // Act (when)
        Student savedStudent = studentLogic.processingData(student);

        // Assert (then)
        assertEquals("Garvit", savedStudent.getName());
        assertEquals(22, savedStudent.getAge());

        // Verify repository interaction
        verify(studentRepository, times(1)).save(student);
    }
}
