package com.zegamer.planes.planeStuff.controllers;

import com.zegamer.planes.planeStuff.entities.Airline;
import com.zegamer.planes.planeStuff.services.AirlineService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/airlines")
@RestController
@RequiredArgsConstructor
public class AirlineController {

    private final AirlineService airlineService;

    @GetMapping("/list-all")
    public ResponseEntity<List<Airline>> listAllAirlines() {
        log.info("Fetching all airlines");
        return ResponseEntity.ok(airlineService.getAllAirlines());
    }

    @GetMapping("/list-airline-by-name")
    public ResponseEntity<List<Airline>> listAirlineByName(@RequestParam("airlineName") String airlineName) {
        log.info("Fetching all airlines by name: {}", airlineName);
        return ResponseEntity.ok(airlineService.getAirlinesByName(airlineName));
    }

    @Transactional
    @PostMapping("/add-airline")
    public ResponseEntity<Void> addAirline(@RequestBody Airline airline) {
        log.info("Adding new airline: {}", airline.getAirlineName());
        airlineService.saveAirlines(airline);
        return ResponseEntity.accepted().build();
    }

    @Transactional
    @PostMapping("/add-multiple-airlines")
    public ResponseEntity<Void> addMultipleAirlines(@RequestBody List<Airline> airlinesList) {
        airlineService.saveAirlines(airlinesList);
        return ResponseEntity.accepted().build();
    }

}
