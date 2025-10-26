package com.Studentsmanagementsystem.service;

import com.Studentsmanagementsystem.entity.Student;
import com.Studentsmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getById(String id) {
        return repo.findById(id).orElse(null);
    }

    public Student create(Student student) {
        return repo.save(student);
    }

    public Student update(String id, Student student) {
        student.setId(id);
        return repo.save(student);
    }

    public void delete(String id) {
        repo.deleteById(id);
    }
}
