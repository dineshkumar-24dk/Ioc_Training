package com.college.eventmanagement.controller;

import com.college.eventmanagement.service.EventService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final EventService eventService;

    public DashboardController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        model.addAttribute("username", authentication.getName());
        model.addAttribute("totalEvents", eventService.getTotalEvents());
        model.addAttribute("upcomingEvents", eventService.getUpcomingEventCount());
        model.addAttribute("totalRegistrations", eventService.getTotalRegistrations());
        model.addAttribute("events", eventService.getUpcomingEvents());
        return "dashboard";
    }
}
