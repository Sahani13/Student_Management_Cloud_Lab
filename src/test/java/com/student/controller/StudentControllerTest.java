package com.student.controller;

import com.student.dto.StudentRequest;
import com.student.entity.Student;
import com.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentService service;

    @InjectMocks
    private StudentController controller;

    private final StudentRequest request =
            new StudentRequest("Kamal Perera", "kamal@gmail.com", "Software Engineering");

    private Student sampleStudent() {
        Student s = new Student();
        s.setId(1L);
        s.setName("Kamal Perera");
        s.setEmail("kamal@gmail.com");
        s.setCourse("Software Engineering");
        return s;
    }

    @Test
    void createReturnsSavedStudent() {
        when(service.create(request)).thenReturn(sampleStudent());
        assertEquals(1L, controller.create(request).getId());
    }

    @Test
    void getAllReturnsStudents() {
        when(service.getAll()).thenReturn(List.of(sampleStudent()));
        assertEquals(1, controller.getAll().size());
    }

    @Test
    void getByIdReturnsStudent() {
        when(service.getById(1L)).thenReturn(sampleStudent());
        assertEquals("Kamal Perera", controller.getById(1L).getName());
    }

    @Test
    void updateReturnsUpdatedStudent() {
        when(service.update(1L, request)).thenReturn(sampleStudent());
        assertEquals("Software Engineering", controller.update(1L, request).getCourse());
    }

    @Test
    void deleteReturnsMessage() {
        assertEquals("Student deleted successfully", controller.delete(1L));
        verify(service).delete(1L);
    }
}