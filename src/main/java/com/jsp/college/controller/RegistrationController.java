package com.jsp.college.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.college.entity.Registration;
import com.jsp.college.service.RegistrationService;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {

	@Autowired
	private RegistrationService registrationService;
	
	@PostMapping
	public Registration CreateRegistration(@RequestBody Registration registration) {
		return registrationService.saveRegistration(registration);
	}
	@GetMapping
	public List<Registration> getAllRegistration() {
	return	registrationService.getAllRegistration();
	}
	@GetMapping("/{id}")
	public Registration getRegistrationById(@PathVariable Long id) {
		return registrationService.getRegistrationById(id);
	}
	@DeleteMapping("/{id}")
	public String DeleteRegistration(@PathVariable Long id) {
		registrationService.deleteRegistration(id);
		return "Registration Deleted Successfully";
	}
	
	
}
