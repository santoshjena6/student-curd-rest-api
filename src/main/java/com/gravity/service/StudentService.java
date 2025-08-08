package com.gravity.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gravity.entity.Student;
import com.gravity.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

   
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

   
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

   
    public Student updateStudent(Integer id, Student updatedStudent) {
        Optional<Student> optional = studentRepository.findById(id);
        if (optional.isPresent()) {
            Student student = optional.get();
            student.setName(updatedStudent.getName());
            student.setAddress(updatedStudent.getAddress());
            return studentRepository.save(student);
        } else {
            return null;
        }
    }

    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }
}
