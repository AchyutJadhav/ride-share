package com.example.ridesharespringboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record RideBookingRequest(
        @NotBlank(message = "Ride mode is required") @Pattern(regexp = "default|mini|sedan|auto") String mode,
        @Positive(message = "Distance must be greater than zero") double distanceKm,
        boolean peakHour) {

}
