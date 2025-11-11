package com.zegamer.planes.planeStuff.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
@Table(name = "airline", schema = "flight_history")
public class Airline {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;


    @Column(name = "airline_name", nullable = false, length = 100)
    String airlineName;

    @Column(name = "country", nullable = false, length = 100)
    String country;

    @Column(name = "iata_code", nullable = false, length = 5)
    String iataCode;

    @Column(name = "icao_code", nullable = false, length = 5)
    String icaoCode;

    @Column(name = "total_flights", nullable = false)
    Integer totalFlights;
}
