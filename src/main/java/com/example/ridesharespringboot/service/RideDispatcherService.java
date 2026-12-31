package com.example.ridesharespringboot.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.ridesharespringboot.config.RideProperties;
import com.example.ridesharespringboot.exception.RideNotFoundException;
import com.example.ridesharespringboot.model.RideTicket;
import com.example.ridesharespringboot.repository.RideTicketRepository;

import jakarta.annotation.PostConstruct;

@Service
public class RideDispatcherService {

    private static final Logger log = LoggerFactory.getLogger(RideDispatcherService.class);

    private final RideOption defaultOption;
    private final RideOption sedanOption;
    private final RideOption autoOption;
    private final SurgePricingEngine surgeEngine;
    private final ObjectProvider<RideTicket> ticketProvider;
    private final RideTicketRepository ticketRepository;
    private final RideProperties props;

    public RideDispatcherService(RideOption defaultOption,
            @Qualifier("sedan") RideOption sedanOption,
            @Qualifier("auto") RideOption autoOption,
            @Lazy SurgePricingEngine surgeEngine,
            ObjectProvider<RideTicket> ticketProvider,
            RideTicketRepository ticketRepository,
            RideProperties props) {
        this.defaultOption = defaultOption;
        this.sedanOption = sedanOption;
        this.autoOption = autoOption;
        this.surgeEngine = surgeEngine;
        this.ticketProvider = ticketProvider;
        this.ticketRepository = ticketRepository;
        this.props = props;
    }

    @PostConstruct
    public void init(){
        log.info("[POST-CONSTRUCT] RideDispatcherService ready for city: {} (Booking fee: ₹{})" + props.city(), props.bookingFee());
    }

    @Transactional
    public RideTicket bookRide(String mode, double distanceKm, boolean isPeekHour){
        String safeMode = mode == null ? "default" : mode.toLowerCase();

        RideOption selected = switch(safeMode){
            case "sedan" -> sedanOption;
            case "auto" -> autoOption;
            default -> defaultOption;
        };

        double fare = selected.calculateFare(distanceKm) + props.bookingFee();

        if(isPeekHour){
            fare *= surgeEngine.getSurgeMultiplier();
        }

        RideTicket rideTicket = ticketProvider.getObject();
        rideTicket.populate(selected.getVehicleType(), fare);

        RideTicket saved = ticketRepository.save(rideTicket);

        log.info("[AUDIT] Saved ride ticket {} ({}) for ₹{}",
                saved.getTicketId(), saved.getVehicleType(), saved.getTotalFare());

        return saved;
    }

    public List<RideTicket> getAllBookedRides() {
        return ticketRepository.findAll();
    }

    public List<RideTicket> getRidesByVehicle(String vehicleType) {
        return ticketRepository.findByVehicleType(vehicleType);
    }

    public RideTicket getRideById(String ticketId) {
        return ticketRepository.findById(ticketId).orElseThrow(() -> new RideNotFoundException(ticketId));
    }

    public List<RideTicket> getRidesAboveFare(Double minFare){
        return ticketRepository.findByTotalFareGreaterThanEqual(minFare);
    }

    public void cancelRide(String ticketId){
        if(!ticketRepository.existsById(ticketId)){
            throw new RideNotFoundException(ticketId);
        }

        //ticketRepository.findById(ticketId).orElseThrow(()-> new RideNotFoundException(ticketId));

        ticketRepository.deleteById(ticketId);
        log.info("[AUDIT] Cancelled ride ticket {}", ticketId);
    }
}
