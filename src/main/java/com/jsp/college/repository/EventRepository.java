package com.jsp.college.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.college.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long>{

}
