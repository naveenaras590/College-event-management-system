package com.jsp.college.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.college.entity.Registration;
import com.jsp.college.repository.RegistrationRepository;

@Service
public class RegistrationService {

	@Autowired
	private RegistrationRepository registrationRepository;
	
	public Registration saveRegistration(Registration registration) {
		return registrationRepository.save(registration);
	}
	
	public List<Registration> getAllRegistration() {
		return registrationRepository.findAll();
	}
	
	public Registration getRegistrationById(Long id) {
		return registrationRepository.findById(id).orElse(null);
	}
	public void deleteRegistration(Long id) {
		registrationRepository.deleteById(id);
	}
}
