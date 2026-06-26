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

import com.jsp.college.entity.Event;
import com.jsp.college.service.Eventservice;

@RestController
@RequestMapping("/api/events")
public class EventController {

	@Autowired
	private Eventservice eventservice;
	
	@PostMapping
	public Event createEvent(@RequestBody Event event) {
		return eventservice.saveEvent(event);
	}
	@GetMapping
	public List<Event> getallEvents() {
		return eventservice.getALLEvents();
	}
	@GetMapping("/{id}")
	public Event getEventByid(@PathVariable Long id) {
		return eventservice.getEventByid(id);
		
	}
	
	@PutMapping("/{id}")
	public Event updateEvent(@PathVariable Long id,@RequestBody Event eventDetails) {
		return eventservice.updateEvent(id, eventDetails);
	}
	@DeleteMapping("/{id}")
	public String deleteEvent(@PathVariable Long id) {
		eventservice.deleteEvent(id);
		return "Event deleted successfully";
	}
	
}
