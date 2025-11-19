package com.project.CycleUp.controller;

import com.project.CycleUp.dto.BookingRequestDTO;
import com.project.CycleUp.model.CustomUserDetails;
import com.project.CycleUp.model.User;
import com.project.CycleUp.service.BookingRequestService;
import com.project.CycleUp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AgentViewController {

    @Autowired
    private BookingRequestService bookingService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/agent-dashboard")
    public String showAgentDashboard(Authentication authentication, Model model) {


        String email = authentication.getName();

        User agent = userRepository.findByEmail(email);

        if (agent == null) {
            throw new IllegalStateException("Logged in agent not found in DB: " + email);
        }

        Long agentId = agent.getId();


        List<BookingRequestDTO> assignedBookings =
                bookingService.getBookingsByAgentDTO(agentId);


        List<BookingRequestDTO> openBookings =
                bookingService.getOpenBookingsDTO();

        model.addAttribute("agentId", agentId);
        model.addAttribute("bookings", assignedBookings);
        model.addAttribute("openBookings", openBookings);

        return "agent-dashboard";
    }

    @GetMapping("/")
    public String redirectHome() {
        return "redirect:/login";
    }
}
