package com.training.studentmanagement.repository;

import java.util.List;
import com.training.studentmanagement.model.Student;

public interface StudentRepository {

    void save(Student student);

    List<Student> findAll();

    Student findById(int id);

    boolean update(Student student);

    boolean deleteById(int id);

    List<Student> searchByName(String name);
}
