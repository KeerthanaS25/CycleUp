package com.project.CycleUp.controller;

import com.project.CycleUp.dto.BookingRequestDTO;
import com.project.CycleUp.service.BookingRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller  // Changed from @RestController to @Controller for page redirects
@RequestMapping("/bookings")
public class BookingRequestController {

    @Autowired
    private BookingRequestService bookingService;


    @PostMapping("/create/{userId}")
    public String createBooking(@PathVariable Long userId,
                                @ModelAttribute BookingRequestDTO bookingDTO) {
        bookingService.createBookingDTO(userId, bookingDTO);
        // redirect to user dashboard or another page if needed
        return "redirect:/home?userId=" + userId;
    }


    @GetMapping("/user/{userId}")
    @ResponseBody
    public List<BookingRequestDTO> getUserBookings(@PathVariable Long userId) {
        return bookingService.getBookingsByUserDTO(userId);
    }


    @GetMapping("/open")
    @ResponseBody
    public List<BookingRequestDTO> getOpenBookings() {
        return bookingService.getOpenBookingsDTO();
    }


    @GetMapping("/agent/{agentId}")
    @ResponseBody
    public List<BookingRequestDTO> getBookingsForAgent(@PathVariable Long agentId) {
        return bookingService.getBookingsByAgentDTO(agentId);
    }


    @PostMapping("/{bookingId}/accept/{agentId}")
    public String acceptBooking(@PathVariable Long bookingId,
                                @PathVariable Long agentId) {
        bookingService.acceptBookingDTO(bookingId, agentId);
        return "redirect:/agent-dashboard?agentId=" + agentId;
    }


    @PostMapping("/{bookingId}/complete")
    public String completeBooking(@PathVariable Long bookingId,
                                  @RequestParam Double weightKg,
                                  @RequestParam int rewardPoints,
                                  @RequestParam Long agentId) {

        bookingService.completeBookingDTO(bookingId, weightKg, null, rewardPoints);
        return "redirect:/agent-dashboard";
    }

}
