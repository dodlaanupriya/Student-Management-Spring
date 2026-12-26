package com.training.studentmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.training.studentmanagement.repository.StudentRepository;
import com.training.studentmanagement.repository.InMemoryStudentRepository;
import com.training.studentmanagement.service.StudentService;

@Configuration
public class AppConfig {

    @Bean
    public StudentRepository studentRepository() {
        return new InMemoryStudentRepository();
    }

    @Bean
    public StudentService studentService(StudentRepository repository) {
        return new StudentService(repository);
    }
}