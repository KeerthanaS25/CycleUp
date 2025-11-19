package com.project.CycleUp.controller;

import com.project.CycleUp.dto.UserDTO;
import com.project.CycleUp.model.User;
import com.project.CycleUp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;


    @GetMapping("/test")
    public String test() {
        return "User controller is working!";
    }


    @PostMapping("/register")
    public UserDTO register(@RequestBody User user) {
        return userService.registerUserDTO(user);
    }


    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User existingUser = userService.getUserByEmail(user.getEmail());
        if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {
            return "Login successful!";
        }
        return "Invalid email or password!";
    }


    @GetMapping("/{id}")
    public UserDTO getUser(@PathVariable Long id) {
        return userService.getUserByIdDTO(id);
    }
}
