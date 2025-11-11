package com.zegamer.planes.planeStuff.controllers;

import com.zegamer.planes.planeStuff.entities.Airline;
import com.zegamer.planes.planeStuff.entities.FlightInformation;
import com.zegamer.planes.planeStuff.entities.FlightSchedule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
public class FlightScheduleController {

    @GetMapping("/flight-schedules")
    public List<FlightSchedule> getSchedules() {
        log.info("Fetching flight schedules");
        return List.of();
    }

    @GetMapping("/airlines")
    public List<Airline> getAirlines() {
        log.info("Fetching airlines");
        return List.of();
    }

    @GetMapping("/flight-information")
    public List<FlightInformation> getFlightInformation() {
        log.info("Fetching flight information");
        return List.of();
    }
}
