package com.project.CycleUp.controller;

import com.project.CycleUp.dto.BookingRequestDTO;
import com.project.CycleUp.dto.UserDTO;
import com.project.CycleUp.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/dashboard")
    public String viewAdminDashboard(Model model) {
        List<UserDTO> users = adminService.getAllUsers();
        List<BookingRequestDTO> bookings = adminService.getAllBookings();

        model.addAttribute("users", users);
        model.addAttribute("bookings", bookings);

        return "admin-dashboard";
    }
}
