package com.zegamer.planes.planestuff.services;

import com.zegamer.planes.planesStuff.provider.models.AirlineCreateRequestDto;
import com.zegamer.planes.planesStuff.provider.models.AirlineResponseDto;
import com.zegamer.planes.planestuff.exceptionhandling.AirlineException;
import com.zegamer.planes.planestuff.exceptionhandling.errordata.AirlineErrorData;
import com.zegamer.planes.planestuff.mappers.AirlineMapper;
import com.zegamer.planes.planestuff.repositories.AirlineRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AirlineService {

    private final AirlineRepository airlineRepository;
    private final AirlineMapper airlineMapper;

    public List<AirlineResponseDto> listAirlines() {
        log.info("Retrieving all airlines from the repository");
        return airlineMapper.mapListAirlineEntityToListAirlineResponseDto(airlineRepository.findAll());
    }

    public List<AirlineResponseDto> findAirlinesByIcaoCode(final String icaoCode) {
        log.info("Retrieving airlines with icao code: {}", icaoCode);
        return airlineMapper.mapListAirlineEntityToListAirlineResponseDto(airlineRepository.findAirlinesByIcaoCode(icaoCode));
    }

    public void saveAirline(final AirlineCreateRequestDto airline) {
        log.info("Saving airline: {}", airline.getAirlineName());

        val airlineDto = airlineMapper.mapAirlineCreateRequestDtoToAirlineDto(airline);

        // Other business logic can be added here if needed
        val existentAirline = findAirlinesByIcaoCode(airlineDto.icaoCode());
        if (existentAirline != null && !existentAirline.isEmpty()) {
            log.error("Airline with ICAO code {} already exists. Skipping save operation.", airlineDto.icaoCode());

            throw AirlineException.builder()
                    .code(AirlineErrorData.AIRLINE_ALREADY_EXISTS.getCode())
                    .httpStatus(AirlineErrorData.AIRLINE_ALREADY_EXISTS.getHttpStatus())
                    .message("You twat, this already exists!")
                    .build();
        }

        val savedAirline = airlineMapper.mapAirlineDtoToAirlineEntity(airlineDto);
        airlineRepository.save(savedAirline);
    }

//    public void saveMultipleAirlines(final List<AirlineResponseDto> airlinesList) {
//        log.info("Saving multiple airlines, count: {}", airlinesList.size());
//
//        val airlineEntities = airlinesList.stream()
//                .map(airlineMapper::mapAirlineResponseDtoToAirlineDto)
//                .map(airlineMapper::mapAirlineDtoToAirlineEntity)
//                .toList();
//
//        airlineRepository.saveAll(airlineEntities);
//    }


}
