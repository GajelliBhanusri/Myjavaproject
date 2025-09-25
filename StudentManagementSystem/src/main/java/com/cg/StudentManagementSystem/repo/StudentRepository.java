package com.cg.StudentManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.StudentManagementSystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}
