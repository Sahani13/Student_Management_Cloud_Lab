package com.student.service;

import com.student.dto.StudentRequest;
import com.student.entity.Student;
import com.student.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    private Student student;
    private final StudentRequest request =
            new StudentRequest("Kamal Perera", "kamal@gmail.com", "Software Engineering");

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1L);
        student.setName("Kamal Perera");
        student.setEmail("kamal@gmail.com");
        student.setCourse("Software Engineering");
    }

    @Test
    void createSavesStudent() {
        when(repository.save(any(Student.class))).thenAnswer(i -> i.getArgument(0));
        Student result = service.create(request);
        assertEquals("Kamal Perera", result.getName());
        assertEquals("kamal@gmail.com", result.getEmail());
    }

    @Test
    void getAllReturnsStudents() {
        when(repository.findAll()).thenReturn(List.of(student));
        assertEquals(1, service.getAll().size());
    }

    @Test
    void getByIdReturnsStudent() {
        when(repository.findById(1L)).thenReturn(Optional.of(student));
        assertEquals(1L, service.getById(1L).getId());
    }

    @Test
    void getByIdThrowsWhenMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> service.getById(99L));
    }

    @Test
    void updateChangesFields() {
        when(repository.findById(1L)).thenReturn(Optional.of(student));
        when(repository.save(any(Student.class))).thenAnswer(i -> i.getArgument(0));
        Student result = service.update(1L,
                new StudentRequest("Nimal Silva", "nimal@gmail.com", "Data Science"));
        assertEquals("Nimal Silva", result.getName());
        assertEquals("Data Science", result.getCourse());
    }

    @Test
    void deleteRemovesStudent() {
        when(repository.findById(1L)).thenReturn(Optional.of(student));
        service.delete(1L);
        verify(repository).delete(student);
    }
}