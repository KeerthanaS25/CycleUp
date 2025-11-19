package com.project.CycleUp.controller;

import com.project.CycleUp.dto.BookingRequestDTO;
import com.project.CycleUp.dto.UserDTO;
import com.project.CycleUp.service.BookingRequestService;
import com.project.CycleUp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private BookingRequestService bookingService;


    @GetMapping("/home")
    public String homePage(@RequestParam Long userId, Model model) {
        UserDTO userDTO = userService.getUserByIdDTO(userId); // now using DTO
        model.addAttribute("userName", userDTO.getName());
        model.addAttribute("walletCoins", userDTO.getWalletCoins());
        model.addAttribute("userId", userId); // keep userId for links
        return "home";
    }


    @GetMapping("/booking-form")
    public String bookingForm(@RequestParam Long userId, Model model) {
        model.addAttribute("userId", userId); // pass userId for form submission
        model.addAttribute("bookingRequest", new BookingRequestDTO()); // DTO instead of entity
        return "booking-form";
    }


    @PostMapping("/booking-form")
    public String submitBooking(@RequestParam Long userId,
                                @ModelAttribute BookingRequestDTO bookingDTO) {
        bookingService.createBookingDTO(userId, bookingDTO); // create via DTO
        return "redirect:/bookings-list?userId=" + userId;
    }


    @GetMapping("/bookings-list")
    public String userBookings(@RequestParam Long userId, Model model) {

        List<BookingRequestDTO> bookings = bookingService.getBookingsByUserDTO(userId);

        List<BookingRequestDTO> active = bookings.stream()
                .filter(b -> !b.getStatus().equalsIgnoreCase("COLLECTED"))
                .toList();

        List<BookingRequestDTO> completed = bookings.stream()
                .filter(b -> b.getStatus().equalsIgnoreCase("COLLECTED"))
                .sorted((a, b) -> b.getPickupDate().compareTo(a.getPickupDate())) // newest first
                .toList();

        model.addAttribute("activeBookings", active);
        model.addAttribute("completedBookings", completed);
        model.addAttribute("userId", userId);

        return "bookings-list";
    }

}
