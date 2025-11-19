package com.project.CycleUp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "booking_requests")
public class BookingRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // link booking to a user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String address;
    private LocalDate pickupDate;
    private LocalTime pickupTime;
    private String wasteType;
    private Double weightKg;
    private String status;
    private Long assignedAgentId;

    public BookingRequest(User user, String address, LocalDate pickupDate, LocalTime pickupTime, String wasteType, String status) {
        this.user = user;
        this.address = address;
        this.pickupDate = pickupDate;
        this.pickupTime = pickupTime;
        this.wasteType = wasteType;
        this.status = status;
    }
}
