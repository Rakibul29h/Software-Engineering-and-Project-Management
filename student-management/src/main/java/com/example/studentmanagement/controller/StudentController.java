package com.example.studentmanagement.controller;

import com.example.studentmanagement.exception.DuplicateStudentException;
import com.example.studentmanagement.exception.StudentNotFoundException;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // POST /api/students  -> Add a student (201 Created)
    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {
        if (studentRepository.existsById(student.getId())) {
            throw new DuplicateStudentException("Student already exists with id: " + student.getId());
        }
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new DuplicateStudentException("Email already in use: " + student.getEmail());
        }
        Student saved = studentRepository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/students  -> Get all students (200 OK)
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // GET /api/students/{id}  -> Get student by ID (200 OK / 404 Not Found)
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return ResponseEntity.ok(student);
    }

    // PUT /api/students/{id}  -> Update student (200 OK / 404 Not Found)
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                 @Valid @RequestBody Student updated) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        if (studentRepository.existsByEmailAndIdNot(updated.getEmail(), id)) {
            throw new DuplicateStudentException("Email already in use: " + updated.getEmail());
        }

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());
        existing.setSemester(updated.getSemester());

        return ResponseEntity.ok(studentRepository.save(existing));
    }

    // DELETE /api/students/{id}  -> Delete student (200 OK / 404 Not Found)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
        return ResponseEntity.ok("Student deleted successfully with id: " + id);
    }
}
