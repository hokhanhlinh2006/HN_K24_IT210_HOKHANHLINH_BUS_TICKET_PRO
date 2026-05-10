package project.bus_ticket_pro.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.bus_ticket_pro.model.dto.TripDTO;
import project.bus_ticket_pro.model.entity.*;
import project.bus_ticket_pro.repository.BusRepository;
import project.bus_ticket_pro.repository.RouteRepository;
import project.bus_ticket_pro.repository.SeatRepository;
import project.bus_ticket_pro.repository.TripRepository;
import project.bus_ticket_pro.service.TripService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TripServiceImpl implements TripService {

    private final TripRepository tripRepository;
    private final RouteRepository routeRepository;
    private final BusRepository busRepository;
    private final SeatRepository seatRepository;

    @Override
    @Transactional
    public void createTrip(TripDTO dto) {
        Route route = routeRepository.findById(dto.getRouteId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy tuyến đường"));
        Bus bus = busRepository.findById(dto.getBusId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy xe"));

        Trip trip = new Trip();
        trip.setRoute(route);
        trip.setBus(bus);
        trip.setDepartureTime(dto.getDepartureTime());
        trip.setPrice(dto.getPrice());
        tripRepository.save(trip);

        // Auto-generate seats based on bus total seats
        for (int i = 1; i <= bus.getTotalSeats(); i++) {
            Seat seat = new Seat();
            seat.setTrip(trip);
            seat.setSeatNumber(String.format("%02d", i));
            seat.setStatus(SeatStatus.AVAILABLE);
            seatRepository.save(seat);
        }
    }

    @Override
    public TripDTO findById(Long id) {
        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chuyến xe"));
        return toDTO(trip);
    }

    @Override
    public List<TripDTO> findAll() {
        return tripRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<TripDTO> searchTrips(Long departureId, Long destinationId, LocalDate date) {
        LocalDateTime startTime = date.atStartOfDay();
        LocalDateTime endTime = date.atTime(LocalTime.MAX);
        List<Trip> trips = tripRepository.searchTrips(departureId, destinationId, startTime, endTime);
        return trips.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private TripDTO toDTO(Trip trip) {
        TripDTO dto = new TripDTO();
        dto.setId(trip.getId());
        dto.setRouteId(trip.getRoute().getId());
        dto.setBusId(trip.getBus().getId());
        dto.setDepartureTime(trip.getDepartureTime());
        dto.setPrice(trip.getPrice());
        dto.setDepartureName(trip.getRoute().getDeparture().getName());
        dto.setDestinationName(trip.getRoute().getDestination().getName());
        dto.setBusInfo(trip.getBus().getLicensePlate() + " - " + trip.getBus().getBusType());
        dto.setDistanceKm(trip.getRoute().getDistanceKm());

        long available = seatRepository.countByTripIdAndStatus(trip.getId(), SeatStatus.AVAILABLE);
        dto.setAvailableSeats((int) available);
        return dto;
    }
}
