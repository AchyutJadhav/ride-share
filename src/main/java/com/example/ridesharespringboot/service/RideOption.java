package com.example.ridesharespringboot.service;

interface RideOption {
    public double calculateFare(double distanceKm);
    public String getVehicleType();
}
