package com.example.ridesharespringboot.service;

import org.springframework.stereotype.Component;

import com.example.ridesharespringboot.config.RideProperties;

@Component("auto")
public class AutoRickshaw implements RideOption {

    private final double ratePerKm;

    public AutoRickshaw(RideProperties rideProperties){
        this.ratePerKm = rideProperties.rates().miniCab();
    }

    @Override
    public double calculateFare(double distanceKm) {
        return distanceKm * ratePerKm;
    }

    @Override
    public String getVehicleType() {
        return "Auto Rickshaw";
    }
}
