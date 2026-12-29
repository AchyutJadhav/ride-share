package com.example.ridesharespringboot.config;

import org.springframework.boot.context.properties.ConfigurationProperties;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;


@ConfigurationProperties(prefix = "app")
public record RideProperties(
        @NotBlank String city,
        @PositiveOrZero double bookingFee,
        @Positive double surgeMultiplier,
        Rates rates) {
    public record Rates(
            double miniCab,
            double sedanCab,
            double autoRickshaw) {
    }
}
