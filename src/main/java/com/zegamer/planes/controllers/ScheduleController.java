package com.zegamer.planes.controllers;

import com.zegamer.planes.entities.Airline;
import com.zegamer.planes.entities.FlightSchedule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
public class ScheduleController {

    @GetMapping("/schedules")
    public List<FlightSchedule> getSchedules() {
        log.info("Fetching flight schedules");
        return null;
    }

    @GetMapping("/airlines")
    public List<Airline> getAirlines() {
        log.info("Fetching airlines");
        return null;
    }
}
