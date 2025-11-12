package com.zegamer.planes.planestuff.repositories;

import com.zegamer.planes.planestuff.entities.FlightInformation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FlightInformationRepository extends JpaRepository<FlightInformation, UUID> {

    List<FlightInformation> findByPlaneType(final String planeType);

}
