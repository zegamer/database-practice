package com.zegamer.planes.planestuff.repositories;

import com.zegamer.planes.planestuff.entities.FlightSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface FlightScheduleRepository extends JpaRepository<FlightSchedule, UUID> {

    List<FlightSchedule> findAllByOriginAirportCode(final String originAirportCode);

    List<FlightSchedule> findAllByDestinationAirportCode(final String destinationAirportCode);

    List<FlightSchedule> findAllByOriginAirportCodeAndDestinationAirportCode(final String originAirportCode, final String destinationAirportCode);

    List<FlightSchedule> findAllByDepartureTimeAfterAndArrivalTimeBefore(final OffsetDateTime departureTime, final OffsetDateTime arrivalTime);
}
