package com.project.CycleUp.service;

import com.project.CycleUp.config.BookingConfig;
import com.project.CycleUp.dto.BookingRequestDTO;
import com.project.CycleUp.dto.UserDTO;
import com.project.CycleUp.model.BookingRequest;
import com.project.CycleUp.model.User;
import com.project.CycleUp.repository.BookingRequestRepository;
import com.project.CycleUp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookingRequestService {

    @Autowired
    private BookingRequestRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookingConfig bookingConfig;

    public BookingRequestService(BookingConfig bookingConfig) {
        this.bookingConfig = bookingConfig;
    }


    @Transactional
    public BookingRequest createBooking(Long userId, BookingRequest booking) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));
        booking.setUser(user);
        booking.setStatus(bookingConfig.getStatusOpen());
        return bookingRepository.save(booking);
    }

    public List<BookingRequest> getBookingsByUser(Long userId) {
        return userRepository.findById(userId)
                .map(bookingRepository::findByUser)
                .orElse(List.of());
    }

    public List<BookingRequest> getOpenBookings() {
        return bookingRepository.findByStatus(bookingConfig.getStatusOpen());
    }

    public List<BookingRequestDTO> getBookingsByAgentDTO(Long agentId) {
        List<BookingRequest> bookings = bookingRepository.findByAssignedAgentId(agentId);
        return bookings.stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Transactional
    public BookingRequest acceptBooking(Long bookingId, Long agentId) {
        BookingRequest br = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingId));

        if (!bookingConfig.getStatusOpen().equals(br.getStatus())) {
            throw new IllegalStateException("Cannot accept a booking that is not OPEN. Current status: " + br.getStatus());
        }

        br.setAssignedAgentId(agentId);
        br.setStatus(bookingConfig.getStatusAccepted());
        return bookingRepository.save(br);
    }

    @Transactional
    public BookingRequest completeBooking(Long bookingId, Double weightKg, String wasteType, int rewardPoints) {
        BookingRequest br = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingId));

        if (!bookingConfig.getStatusAccepted().equals(br.getStatus())) {
            throw new IllegalStateException("Cannot complete a booking that is not ACCEPTED. Current status: " + br.getStatus());
        }

        br.setWeightKg(weightKg);
        if (wasteType != null) {
            br.setWasteType(wasteType);
        }
        br.setStatus(bookingConfig.getStatusCollected());
        bookingRepository.save(br);

        // Credit user wallet
        User user = br.getUser();
        user.setWalletCoins(user.getWalletCoins() + rewardPoints);
        userRepository.save(user);

        return br;
    }



    private UserDTO mapToUserDTO(User user) {
        return new UserDTO(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getWalletCoins());
    }

    private BookingRequestDTO mapToDTO(BookingRequest br) {
        return new BookingRequestDTO(
                br.getId(),
                mapToUserDTO(br.getUser()),
                br.getAddress(),
                br.getPickupDate(),
                br.getPickupTime(),
                br.getWasteType(),
                br.getWeightKg(),
                br.getStatus(),
                br.getAssignedAgentId()
        );
    }

    private BookingRequest mapToEntity(BookingRequestDTO dto) {
        BookingRequest br = new BookingRequest();
        br.setAddress(dto.getAddress());
        br.setPickupDate(dto.getPickupDate());
        br.setPickupTime(dto.getPickupTime());
        br.setWasteType(dto.getWasteType());
        br.setWeightKg(dto.getWeightKg());
        br.setStatus(dto.getStatus());
        br.setAssignedAgentId(dto.getAssignedAgentId());
        return br;
    }



    public BookingRequestDTO createBookingDTO(Long userId, BookingRequestDTO bookingDTO) {
        BookingRequest entity = mapToEntity(bookingDTO);
        BookingRequest saved = createBooking(userId, entity);
        return mapToDTO(saved);
    }

    public List<BookingRequestDTO> getBookingsByUserDTO(Long userId) {
        return getBookingsByUser(userId).stream().map(this::mapToDTO).toList();
    }

    public List<BookingRequestDTO> getOpenBookingsDTO() {
        return getOpenBookings().stream().map(this::mapToDTO).toList();
    }

    public BookingRequestDTO acceptBookingDTO(Long bookingId, Long agentId) {
        return mapToDTO(acceptBooking(bookingId, agentId));
    }

    public BookingRequestDTO completeBookingDTO(Long bookingId, Double weightKg, String wasteType, int rewardPoints) {
        return mapToDTO(completeBooking(bookingId, weightKg, wasteType, rewardPoints));
    }
}
