package com.student.service;

import com.student.dto.StudentRequest;
import com.student.entity.Student;
import com.student.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student create(StudentRequest request) {
        Student student = new Student();
        apply(student, request);
        return repository.save(student);
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student update(Long id, StudentRequest request) {
        Student student = getById(id);
        apply(student, request);
        return repository.save(student);
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }

    private void apply(Student student, StudentRequest request) {
        student.setName(request.name());
        student.setEmail(request.email());
        student.setCourse(request.course());
    }
}