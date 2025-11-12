package com.zegamer.planes.planestuff.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;


@Data
@Entity
@Table(name = "flight_information", schema = "flight_history")
public class FlightInformation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(name = "plane_type", nullable = false, length = 100)
    String planeType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "airline_id", nullable = false)
    Airline airline;

    @Column(name = "flight_number", nullable = false, length = 10)
    String flightNumber;

    @Column(name = "capacity", nullable = false)
    Integer capacity;
}
