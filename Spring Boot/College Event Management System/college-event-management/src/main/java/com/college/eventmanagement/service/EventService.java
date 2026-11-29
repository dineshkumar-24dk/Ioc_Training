package com.college.eventmanagement.service;

import com.college.eventmanagement.entity.CollegeEvent;
import com.college.eventmanagement.entity.EventRegistration;
import com.college.eventmanagement.repository.CollegeEventRepository;
import com.college.eventmanagement.repository.EventRegistrationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {

    private final CollegeEventRepository eventRepository;
    private final EventRegistrationRepository registrationRepository;

    public EventService(CollegeEventRepository eventRepository,
                        EventRegistrationRepository registrationRepository) {
        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
    }

    public List<CollegeEvent> getAllEvents() {
        return eventRepository.findAllByOrderByEventDateTimeAsc();
    }

    public List<CollegeEvent> getUpcomingEvents() {
        return eventRepository.findByEventDateTimeAfterOrderByEventDateTimeAsc(LocalDateTime.now());
    }

    public CollegeEvent getEvent(Long id) {
        return eventRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found"));
    }

    public CollegeEvent saveEvent(CollegeEvent event) {
        return eventRepository.save(event);
    }

    @Transactional
    public void deleteEvent(Long id) {
        CollegeEvent event = getEvent(id);
        // Delete registrations first to avoid foreign-key constraint failures.
        List<EventRegistration> registrations = registrationRepository.findByEventIdOrderByRegisteredAtAsc(id);
        registrationRepository.deleteAll(registrations);
        eventRepository.delete(event);
    }

    @Transactional
    public String register(Long eventId, String username) {
        CollegeEvent event = getEvent(eventId);

        if (event.getEventDateTime().isBefore(LocalDateTime.now())) {
            return "Registration is closed because this event has already started.";
        }
        if (registrationRepository.existsByEventIdAndStudentUsername(eventId, username)) {
            return "You are already registered for this event.";
        }
        if (registrationRepository.countByEventId(eventId) >= event.getCapacity()) {
            return "Sorry, all seats for this event are filled.";
        }

        EventRegistration registration = new EventRegistration();
        registration.setEvent(event);
        registration.setStudentUsername(username);
        registrationRepository.save(registration);
        return "Registration successful!";
    }

    public List<EventRegistration> getMyRegistrations(String username) {
        return registrationRepository.findByStudentUsernameOrderByRegisteredAtDesc(username);
    }

    public List<EventRegistration> getEventRegistrations(Long eventId) {
        return registrationRepository.findByEventIdOrderByRegisteredAtAsc(eventId);
    }

    public long getRegistrationCount(Long eventId) {
        return registrationRepository.countByEventId(eventId);
    }

    public long getTotalEvents() {
        return eventRepository.count();
    }

    public long getTotalRegistrations() {
        return registrationRepository.count();
    }

    public long getUpcomingEventCount() {
        return eventRepository.countByEventDateTimeAfter(LocalDateTime.now());
    }
}
