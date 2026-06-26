package com.jsp.college.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.college.entity.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Long>{

}
