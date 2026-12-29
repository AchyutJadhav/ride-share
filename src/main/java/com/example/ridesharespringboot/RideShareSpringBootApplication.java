package com.example.ridesharespringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.example.ridesharespringboot.config.RideProperties;

@SpringBootApplication
@EnableConfigurationProperties(RideProperties.class)
public class RideShareSpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(RideShareSpringBootApplication.class, args);
    }
}
