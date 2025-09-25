package com.cg.StudentManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.cg.StudentManagementSystem.entity.Student;
import com.cg.StudentManagementSystem.service.StudentService;

public class StudentController {
	@Autowired
	StudentService service;
	//1.Show list of Students
	@GetMapping
	public String viewHomePage(Model model)
	{
		model.addAttribute("listStudents",service.getAllStudents() );
		return "index";
	}
	//2. Show Form for new Student
	@GetMapping("/new")
	public String  showNewStudentForm(Model model)
	{
		model.addAttribute("student", new Student());
		return "create";
	}
	//3.Save Student
	@PostMapping
	public String saveStudent(@ModelAttribute("student") Student student)
	{
		service.saveStudent(student);
		return "redirect:/students";
	}
	//4.show Form editing students
	@GetMapping("/edit/{id}")
	public String showEditStudentForm(@PathVariable("id") Long id,Model model)
	{
		model.addAttribute("student", service.getStudentById(id));
		return "edit";
	}
	//5.Update Student
	@PostMapping("/update/{id}")
	public String updateStudent(@PathVariable Long id,@ModelAttribute("student") Student student)
	{
		Student existing=service.getStudentById(id);
		existing.setName(student.getName());
		existing.setEmail(student.getEmail());
		existing.setDepartment(student.getDepartment());
		service.saveStudent(existing);
		return "redirect:/students";
	}
	@GetMapping("/delete/{id}")
	public String deleteStudent(@PathVariable("id") Long id)
	{
		service.deleteStudent(id);
		return "redirect:/students";
	}

}
