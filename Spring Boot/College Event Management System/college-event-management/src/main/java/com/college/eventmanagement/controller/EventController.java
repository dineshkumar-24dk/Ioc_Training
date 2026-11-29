package com.college.eventmanagement.controller;

import com.college.eventmanagement.entity.CollegeEvent;
import com.college.eventmanagement.service.EventService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/events")
    public String listEvents(Model model) {
        model.addAttribute("events", eventService.getAllEvents());
        return "events";
    }

    @GetMapping("/events/{id}")
    public String eventDetails(@PathVariable Long id, Model model, Authentication authentication) {
        CollegeEvent event = eventService.getEvent(id);
        model.addAttribute("event", event);
        model.addAttribute("registeredCount", eventService.getRegistrationCount(id));
        if (authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"))) {
            model.addAttribute("registrations", eventService.getEventRegistrations(id));
        }
        model.addAttribute("username", authentication.getName());
        return "event-details";
    }

    @GetMapping("/admin/events/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String newEvent(Model model) {
        model.addAttribute("event", new CollegeEvent());
        model.addAttribute("pageTitle", "Create event");
        return "event-form";
    }

    @PostMapping("/admin/events")
    @PreAuthorize("hasRole('ADMIN')")
    public String createEvent(@Valid @ModelAttribute("event") CollegeEvent event,
                              BindingResult result, Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Create event");
            return "event-form";
        }
        eventService.saveEvent(event);
        redirectAttributes.addFlashAttribute("successMessage", "Event created successfully.");
        return "redirect:/events";
    }

    @GetMapping("/admin/events/{id}/edit")
    @PreAuthorize("hasRole('ADMIN')")
    public String editEvent(@PathVariable Long id, Model model) {
        model.addAttribute("event", eventService.getEvent(id));
        model.addAttribute("pageTitle", "Edit event");
        return "event-form";
    }

    @PostMapping("/admin/events/{id}/edit")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateEvent(@PathVariable Long id,
                              @Valid @ModelAttribute("event") CollegeEvent form,
                              BindingResult result, Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            form.setId(id);
            model.addAttribute("pageTitle", "Edit event");
            return "event-form";
        }
        CollegeEvent existing = eventService.getEvent(id);
        existing.setTitle(form.getTitle());
        existing.setCategory(form.getCategory());
        existing.setDescription(form.getDescription());
        existing.setVenue(form.getVenue());
        existing.setEventDateTime(form.getEventDateTime());
        existing.setCapacity(form.getCapacity());
        eventService.saveEvent(existing);
        redirectAttributes.addFlashAttribute("successMessage", "Event updated successfully.");
        return "redirect:/events/" + id;
    }

    @PostMapping("/admin/events/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteEvent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        eventService.deleteEvent(id);
        redirectAttributes.addFlashAttribute("successMessage", "Event deleted.");
        return "redirect:/events";
    }

    @PostMapping("/events/{id}/register")
    @PreAuthorize("hasRole('STUDENT')")
    public String register(@PathVariable Long id, Authentication authentication,
                           RedirectAttributes redirectAttributes) {
        String message = eventService.register(id, authentication.getName());
        if (message.startsWith("Registration successful")) {
            redirectAttributes.addFlashAttribute("successMessage", message);
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", message);
        }
        return "redirect:/events/" + id;
    }

    @GetMapping("/my-registrations")
    @PreAuthorize("hasRole('STUDENT')")
    public String myRegistrations(Authentication authentication, Model model) {
        model.addAttribute("registrations",
            eventService.getMyRegistrations(authentication.getName()));
        return "my-registrations";
    }
}
