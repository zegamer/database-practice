package com.zegamer.planes.planeStuff.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "flight_schedule", schema = "flight_history")
public class FlightSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id", nullable = false)
    FlightInformation flightInformation;

    @Column(name = "departure_time", nullable = false)
    OffsetDateTime departureTime;

    @Column(name = "arrival_time", nullable = false)
    OffsetDateTime arrivalTime;

    @Column(name = "origin_airport_code", nullable = false, length = 5)
    String originAirportCode;

    @Column(name = "destination_airport_code", nullable = false, length = 5)
    String destinationAirportCode;
}
