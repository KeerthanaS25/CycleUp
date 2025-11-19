package com.project.CycleUp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDTO {
    private Long id;
    private UserDTO user;
    private String address;
    private LocalDate pickupDate;
    private LocalTime pickupTime;
    private String wasteType;
    private Double weightKg;
    private String status;
    private Long assignedAgentId;
}
