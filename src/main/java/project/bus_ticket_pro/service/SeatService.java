package project.bus_ticket_pro.service;

import project.bus_ticket_pro.model.dto.SeatDTO;

import java.util.List;

public interface SeatService {
    List<SeatDTO> getSeatsByTrip(Long tripId);
    void releaseExpiredSeats();
}
