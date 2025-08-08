package com.gravity.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.gravity.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
