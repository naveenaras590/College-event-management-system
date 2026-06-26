package com.jsp.college.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.college.entity.Event;
import com.jsp.college.repository.EventRepository;

@Service
public class Eventservice {

	@Autowired
	private EventRepository eventRepository;
	
	public Event saveEvent(Event event) {
		return eventRepository.save(event);
	}
	
	public List<Event> getALLEvents() {
		return eventRepository.findAll();
	}
	
	public Event getEventByid(Long id) {
		return eventRepository.findById(id).orElse(null);
	}
	public Event updateEvent(Long id,Event eventDetails) {
		Event event = eventRepository.findById(id).orElse(null);
		if(event != null) {
			event.setTitle(eventDetails.getTitle());
			event.setDescription(eventDetails.getDescription());
			event.setVenue(eventDetails.getVenue());
			event.setEventDate(eventDetails.getEventDate());
			event.setOrganizer(eventDetails.getOrganizer());
			return eventRepository.save(event);
		}
		return null;
	}
	public void deleteEvent(Long id) {
		eventRepository.deleteById(id);
	}
}
