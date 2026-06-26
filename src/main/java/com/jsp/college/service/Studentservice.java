package com.jsp.college.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.college.entity.Student;
import com.jsp.college.repository.StudentRepository;

@Service
public class Studentservice {

	@Autowired
	private StudentRepository studentRepository;
	
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}
	public List<Student> getallStudent() {
		return studentRepository.findAll();
	}
	public Student getStudentByid(Long id) {
		return studentRepository.findById(id).orElse(null);
	}
	public Student updaStudent(Long id,Student studentDetails) {
		Student student = studentRepository.findById(id).orElse(null);
		if(student != null) {
			student.setName(studentDetails.getName());
			student.setEmail(studentDetails.getEmail());
			student.setDepartment(studentDetails.getDepartment());
			student.setUsn(studentDetails.getUsn());
			return studentRepository.save(student);
		}
		return null;
	}
	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}
}
