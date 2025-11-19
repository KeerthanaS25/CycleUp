package com.project.CycleUp.service;

import com.project.CycleUp.dto.BookingRequestDTO;
import com.project.CycleUp.dto.UserDTO;
import com.project.CycleUp.model.BookingRequest;
import com.project.CycleUp.model.User;
import com.project.CycleUp.repository.BookingRequestRepository;
import com.project.CycleUp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookingRequestRepository bookingRepository;

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::toUserDTO).toList();
    }

    public List<BookingRequestDTO> getAllBookings() {
        return bookingRepository.findAll().stream().map(this::toBookingDTO).toList();
    }

    private UserDTO toUserDTO(User user) {
        return new UserDTO(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getWalletCoins());
    }

    private BookingRequestDTO toBookingDTO(BookingRequest br) {
        return new BookingRequestDTO(
                br.getId(),
                toUserDTO(br.getUser()),
                br.getAddress(),
                br.getPickupDate(),
                br.getPickupTime(),
                br.getWasteType(),
                br.getWeightKg(),
                br.getStatus(),
                br.getAssignedAgentId()
        );
    }

}
