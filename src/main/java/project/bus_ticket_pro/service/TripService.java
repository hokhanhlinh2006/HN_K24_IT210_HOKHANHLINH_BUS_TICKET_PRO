package project.bus_ticket_pro.service;

import project.bus_ticket_pro.model.dto.TripDTO;

import java.time.LocalDate;
import java.util.List;

public interface TripService {
    void createTrip(TripDTO dto);
    TripDTO findById(Long id);
    List<TripDTO> findAll();
    List<TripDTO> searchTrips(Long departureId, Long destinationId, LocalDate date);
}
