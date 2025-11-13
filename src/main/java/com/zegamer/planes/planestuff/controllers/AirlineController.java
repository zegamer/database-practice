package com.zegamer.planes.planestuff.controllers;

import com.zegamer.planes.planesStuff.provider.controllers.AirlinesApi;
import com.zegamer.planes.planesStuff.provider.models.AirlineCreateRequestDto;
import com.zegamer.planes.planesStuff.provider.models.AirlineResponseDto;
import com.zegamer.planes.planesStuff.provider.models.AirlineUpdateRequestDto;
import com.zegamer.planes.planestuff.services.AirlineService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class AirlineController implements AirlinesApi{

    private final AirlineService airlineService;

    //TODO:
    // Implement patch and delete calls
    // Check from copilot what is best industry practices for mappers and services
    // Implement exception correctly

    @Transactional
    @Override
    public ResponseEntity<AirlineResponseDto> createAirline(final AirlineCreateRequestDto airlineCreateRequestDto) {
        log.info("Adding new airline: {}", airlineCreateRequestDto.getAirlineName());
        airlineService.saveAirline(airlineCreateRequestDto);
        return ResponseEntity.accepted().build();
    }

    @Transactional
    @Override
    public ResponseEntity<Void> deleteAirline(String icaoCode) {
        return null;
    }

    @Override
    public ResponseEntity<List<AirlineResponseDto>> getAirlineByIcao(String icaoCode) {
        return ResponseEntity.ok(airlineService.findAirlinesByIcaoCode(icaoCode));
    }

    @Override
    public ResponseEntity<List<AirlineResponseDto>> listAirlines(Integer page, Integer size) {
        return ResponseEntity.ok(airlineService.listAirlines());
    }

    @Transactional
    @Override
    public ResponseEntity<AirlineResponseDto> updateAirline(String icaoCode, AirlineUpdateRequestDto airlineUpdateRequestDto) {
        return null;
    }

//    @Transactional
//    @PostMapping("/add-multiple-airlines")
//    public ResponseEntity<Void> addMultipleAirlines(@RequestBody List<AirlineResponseDto> airlinesList) {
//        airlineService.saveMultipleAirlines(airlinesList);
//        return ResponseEntity.accepted().build();
//    }

}
