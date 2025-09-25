package com.cg.StudentManagementSystem.service;

import java.util.List;

import com.cg.StudentManagementSystem.entity.Student;

public interface StudentService {
public List<Student> getAllStudents();
	
	public Student getStudentById(Long id);
	
	public void saveStudent(Student student);
	
	public void deleteStudent(Long id);

}
