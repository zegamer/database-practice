package com.zegamer.planes.planestuff.dtos;

import java.util.UUID;

public record AirlineDto (
        UUID id,
        String airlineName,
        String country,
        String iataCode,
        String icaoCode,
        Integer totalFlights
) {
}
