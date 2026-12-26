package com.training.studentmanagement.service;

import java.util.List;

import com.training.studentmanagement.model.Student;
import com.training.studentmanagement.repository.StudentRepository;

public class StudentService {

    private final StudentRepository repository;

    // Constructor Dependency Injection
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(Student student) {

        if (student.getFullName() == null ||
                student.getFullName().trim().length() < 2) {
            throw new IllegalArgumentException("Invalid student name");
        }

        if (student.getEmail() == null ||
                !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email address");
        }

        if (student.getCourse() == null ||
                student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course is required");
        }

        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }

        if (repository.findById(student.getId()) != null) {
            throw new IllegalArgumentException("Student ID already exists");
        }

        repository.save(student);
        System.out.println("Student added successfully!");
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(int id) {
        return repository.findById(id);
    }

    public boolean updateStudent(Student student) {
        return repository.update(student);
    }

    public boolean deleteStudent(int id) {
        return repository.deleteById(id);
    }

    public List<Student> searchStudents(String name) {
        return repository.searchByName(name);
    }
}