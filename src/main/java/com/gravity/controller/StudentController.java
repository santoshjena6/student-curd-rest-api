package com.gravity.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gravity.entity.Student;
import com.gravity.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 1. POST - Create student
    @PostMapping
    public Student createStudent(@RequestBody Student st) {
        return studentService.createStudent(st);
    }

  
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

   
    @GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

   
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    // 5. PATCH - Partial update (just name and address)
    @PatchMapping("/{id}")
    public Student patchStudent(@PathVariable Integer id, @RequestBody Student partial) {
        Optional<Student> optional = studentService.getStudentById(id);
        if (optional.isPresent()) {
            Student existing = optional.get();
            if (partial.getName() != null) existing.setName(partial.getName());
            if (partial.getAddress() != null) existing.setAddress(partial.getAddress());
            return studentService.createStudent(existing);
        } else {
            return null;
        }
    }

   
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
    }
}
