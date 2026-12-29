package com.example.ridesharespringboot.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ridesharespringboot.dto.RideBookingRequest;
import com.example.ridesharespringboot.model.RideTicket;
import com.example.ridesharespringboot.service.RideDispatcherService;

@RestController
@RequestMapping("/api/")

public class RideController {
    public final RideDispatcherService rideDispatcherService;

    public RideController(RideDispatcherService rideDispatcherService) {
        this.rideDispatcherService = rideDispatcherService;
    }

    @PostMapping("book")
    public ResponseEntity<RideTicket> bookRide(@RequestBody RideBookingRequest request) {
        RideTicket ticket = rideDispatcherService.bookRide(request.mode(), request.distanceKm(), request.peakHour());

        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    @GetMapping("rides")
    public ResponseEntity<List<RideTicket>> getAllRides(
            @RequestParam(required = false) String vehicleType,
            @RequestParam(required = false) Double minFare) {
        if (vehicleType != null && !vehicleType.isBlank()) {
            return ResponseEntity.ok(rideDispatcherService.getRidesByVehicle(vehicleType));
        }

        if (minFare != null) {
            return ResponseEntity.ok(rideDispatcherService.getRidesAboveFare(minFare));
        }

        return ResponseEntity.ok(rideDispatcherService.getAllBookedRides());
    }

    @GetMapping("ride/{ticketId}")
    public ResponseEntity<RideTicket> getRideById(@PathVariable String ticketId) {
        return rideDispatcherService.getRideById(ticketId).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("ride/{ticketId}")
    public ResponseEntity<Void> cancelRide(
            @PathVariable String ticketId) {
        return rideDispatcherService.cancelRide(ticketId) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
