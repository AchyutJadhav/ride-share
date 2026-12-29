package com.example.ridesharespringboot.model;

import java.time.LocalTime;
import java.util.UUID;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="ride_tickets")
@Scope("prototype")
@Component

public class RideTicket {
    @Id
    @Column(name="ticket_id", length=20)
    private String ticketId;

    @Column(name = "created_at", nullable=false)
    private LocalTime createdAt;

    @Column(name = "vehicle-type", length=50, nullable=false)
    private String vehicleType;

    @Column(name="total_fare", nullable = false)
    private double totalFare;

    public RideTicket(){
        this.ticketId = UUID.randomUUID().toString().substring(0,8);
        this.createdAt = LocalTime.now();
    }

    public void populate(String vehicleType, double totalFare){
        this.vehicleType = vehicleType;
        this.totalFare = totalFare;
    }

    public String getTicketId() {
        return ticketId;
    }

    public LocalTime getCreatedAt() {
        return createdAt;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getTotalFare() {
        return totalFare;
    }
    
}
