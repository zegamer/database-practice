package com.zegamer.planes.planeStuff.repositories;

import com.zegamer.planes.planeStuff.entities.Airline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AirlineRepository extends JpaRepository<Airline, UUID> {

    List<Airline> findByAirlineName(final String airlineName);

}
