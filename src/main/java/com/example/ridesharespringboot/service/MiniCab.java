package com.example.ridesharespringboot.service;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.example.ridesharespringboot.config.RideProperties;

@Component
@Primary

public class MiniCab implements RideOption{

    private final double ratePerKm;

    public MiniCab(RideProperties rideProperties){
        this.ratePerKm = rideProperties.rates().miniCab();
    }
    
    public double calculateFare(double distanceKm){
        return distanceKm*ratePerKm;
    }

    public String getVehicleType(){
        return "Mini cab";
    }
}
