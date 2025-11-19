package com.project.CycleUp.repository;

import com.project.CycleUp.model.BookingRequest;
import com.project.CycleUp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRequestRepository extends JpaRepository<BookingRequest, Long> {
    List<BookingRequest> findByUser(User user);
    List<BookingRequest> findByStatus(String status);
    List<BookingRequest> findByAssignedAgentId(Long agentId);

}
