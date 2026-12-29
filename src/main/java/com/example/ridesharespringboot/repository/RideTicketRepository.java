package com.example.ridesharespringboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ridesharespringboot.model.RideTicket;

public interface RideTicketRepository extends JpaRepository<RideTicket, String>{
    List<RideTicket> findByVehicleType(String vehicleType);
    List<RideTicket> findByTotalFareGreaterThanEqual(Double totalFare);
}
