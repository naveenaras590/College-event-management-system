package com.jsp.college.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.college.entity.Student;
import com.jsp.college.service.Studentservice;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	@Autowired
	private Studentservice studentservice;
	
	@PostMapping
	public Student createStudent(@RequestBody Student student) {
		return studentservice.saveStudent(student);
	}
	@GetMapping
	public List<Student> getAllStudent() {
		return studentservice.getallStudent();
	}
	@GetMapping("/{id}")
	public Student getStudentByid(@PathVariable Long id) {
		return studentservice.getStudentByid(id);
	}
	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable Long id,@RequestBody Student studentDetails) {
		return studentservice.updaStudent(id, studentDetails);
	}
	
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Long id) {
		studentservice.deleteStudent(id);
		return "Student deleted sucessfully";
	}
}
