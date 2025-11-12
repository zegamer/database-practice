package com.zegamer.planes.planestuff.services;


import com.zegamer.planes.planestuff.entities.Airline;
import com.zegamer.planes.planestuff.repositories.AirlineRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AirlineService {

    private final AirlineRepository airlineRepository;

    public List<Airline> getAllAirlines() {
        log.info("Retrieving all airlines from the repository");
        return airlineRepository.findAll();
    }

    public List<Airline> getAirlinesByName(String name) {
        log.info("Retrieving airlines with name: {}", name);
        return airlineRepository.findByAirlineName(name);
    }

    public void saveAirlines(final Airline airline) {
        log.info("Saving airline: {}", airline.getAirlineName());
        airlineRepository.save(airline);
    }

    public void saveAirlines(final List<Airline> airlines) {
        airlineRepository.saveAll(airlines);
    }


}
