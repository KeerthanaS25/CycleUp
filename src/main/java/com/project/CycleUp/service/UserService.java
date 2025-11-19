package com.project.CycleUp.service;

import com.project.CycleUp.dto.UserDTO;
import com.project.CycleUp.model.User;
import com.project.CycleUp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }


    private UserDTO toDTO(User user) {
        if (user == null) return null;
        return new UserDTO(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getWalletCoins());
    }


    public UserDTO registerUserDTO(User user) {
        return toDTO(registerUser(user));
    }

    public UserDTO getUserByIdDTO(Long id) {
        return toDTO(getUserById(id));
    }

    public UserDTO getUserByEmailDTO(String email) {
        return toDTO(getUserByEmail(email));
    }
}
