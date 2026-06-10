package com.example.studentcrud1.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.studentcrud1.model.Student;
import com.example.studentcrud1.repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student saveStudent(Student s) { return repo.save(s); }
    public List<Student> getAllStudents() { return repo.findAll(); }
    public Student getStudentById(int id) { return repo.findById(id).orElse(null); }
    public Student updateStudent(Student s) { return repo.save(s); }
    public void deleteStudent(int id) { repo.deleteById(id); }
}