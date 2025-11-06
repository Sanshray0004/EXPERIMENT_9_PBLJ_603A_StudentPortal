package com.example.studentapp.service;

import com.example.studentapp.entity.Student;
import com.example.studentapp.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Optional<Student> getById(Long id) {
        return repo.findById(id);
    }

    public Student create(Student student) {
        return repo.save(student);
    }

    public Student update(Long id, Student payload) {
        return repo.findById(id).map(s -> {
            s.setName(payload.getName());
            s.setDepartment(payload.getDepartment());
            s.setGpa(payload.getGpa());
            return repo.save(s);
        }).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    // Transaction management example:
    // create two students in one transaction; if any error occurs, rollback everything
    @Transactional
    public void createTwoStudentsOrRollback(Student s1, Student s2, boolean triggerError) {
        repo.save(s1);
        repo.save(s2);
        if (triggerError) {
            throw new RuntimeException("Simulated error to test rollback");
        }
    }
}
