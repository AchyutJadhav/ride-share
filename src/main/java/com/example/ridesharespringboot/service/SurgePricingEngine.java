package com.example.ridesharespringboot.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import com.example.ridesharespringboot.config.RideProperties;

@Component
@Lazy
public class SurgePricingEngine {
    private static final Logger log = LoggerFactory.getLogger(SurgePricingEngine.class);
    private final double surgeMultiplier;

    public SurgePricingEngine(RideProperties props){
        surgeMultiplier = props.surgeMultiplier();
        log.info("[LAZY INIT] SurgePricingEngine initialized with {}x multiplier...", surgeMultiplier);
    }

    public double getSurgeMultiplier(){
        return surgeMultiplier;
    }
}
