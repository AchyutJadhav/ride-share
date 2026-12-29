package com.example.ridesharespringboot.service;

import org.springframework.stereotype.Component;

import com.example.ridesharespringboot.config.RideProperties;

@Component("sedan")

public class SedanCab implements RideOption{

    private final double ratePerKm;

    public SedanCab(RideProperties rideProperties){
        this.ratePerKm = rideProperties.rates().miniCab();
    }

    public double calculateFare(double distanceKm){
        return distanceKm*ratePerKm;
    }

    public String getVehicleType(){
        return "Sedan cab";
    }
}