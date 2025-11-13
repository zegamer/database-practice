package com.zegamer.planes.planestuff.mappers;

import com.zegamer.planes.planesStuff.provider.models.AirlineCreateRequestDto;
import com.zegamer.planes.planesStuff.provider.models.AirlineResponseDto;
import com.zegamer.planes.planestuff.dtos.AirlineDto;
import com.zegamer.planes.planestuff.entities.Airline;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Mapper(componentModel = "spring")
public interface AirlineMapper {

    @Named("mapAirlineCreateRequestDtoToAirlineDto")
    @Mapping(source = "airlineName", target = "airlineName")
    @Mapping(source = "country", target = "country")
    @Mapping(source = "iataCode", target = "iataCode")
    @Mapping(source = "icaoCode", target = "icaoCode")
    @Mapping(source = "totalFlights", target = "totalFlights")
    AirlineDto mapAirlineCreateRequestDtoToAirlineDto(final AirlineCreateRequestDto airlineCreateRequestDto);


    @Named("mapListAirlineEntityToListAirlineResponseDto")
    @IterableMapping(qualifiedByName = "mapAirlineEntityToAirlineResponseDto")
    List<AirlineResponseDto> mapListAirlineEntityToListAirlineResponseDto(final List<Airline> airline);


    @Named("mapAirlineEntityToAirlineResponseDto")
    @Mapping(source = "id", target = "id")
    @Mapping(source = "airlineName", target = "airlineName")
    @Mapping(source = "country", target = "country")
    @Mapping(source = "iataCode", target = "iataCode")
    @Mapping(source = "icaoCode", target = "icaoCode")
    @Mapping(source = "totalFlights", target = "totalFlights")
    AirlineResponseDto mapAirlineEntityToAirlineResponseDto(final Airline airline);


    @Named("mapAirlineEntityToAirlineDto")
    @Mapping(source = "id", target = "id")
    @Mapping(source = "airlineName", target = "airlineName")
    @Mapping(source = "country", target = "country")
    @Mapping(source = "iataCode", target = "iataCode")
    @Mapping(source = "icaoCode", target = "icaoCode")
    @Mapping(source = "totalFlights", target = "totalFlights")
    AirlineDto mapAirlineEntityToAirlineDto(final Airline airline);


    @Named("mapAirlineDtoToAirlineEntity")
    @Mapping(source = "id", target = "id")
    @Mapping(source = "airlineName", target = "airlineName")
    @Mapping(source = "country", target = "country")
    @Mapping(source = "iataCode", target = "iataCode")
    @Mapping(source = "icaoCode", target = "icaoCode")
    @Mapping(source = "totalFlights", target = "totalFlights")
    Airline mapAirlineDtoToAirlineEntity(final AirlineDto airlineDto);


}
