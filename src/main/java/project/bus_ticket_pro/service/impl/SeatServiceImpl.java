package project.bus_ticket_pro.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.bus_ticket_pro.model.dto.SeatDTO;
import project.bus_ticket_pro.model.entity.Seat;
import project.bus_ticket_pro.model.entity.SeatStatus;
import project.bus_ticket_pro.model.entity.Ticket;
import project.bus_ticket_pro.model.entity.TicketStatus;
import project.bus_ticket_pro.repository.SeatRepository;
import project.bus_ticket_pro.repository.TicketRepository;
import project.bus_ticket_pro.service.SeatService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeatServiceImpl implements SeatService {

    private final SeatRepository seatRepository;
    private final TicketRepository ticketRepository;

    @Override
    public List<SeatDTO> getSeatsByTrip(Long tripId) {
        return seatRepository.findByTripIdOrderBySeatNumberAsc(tripId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    @Scheduled(fixedRate = 60000) // Run every 1 minute
    public void releaseExpiredSeats() {
        LocalDateTime cutoff = LocalDateTime.now().minusMinutes(15);
        List<Seat> expiredSeats = seatRepository.findByStatusAndHeldAtBefore(SeatStatus.PENDING, cutoff);

        for (Seat seat : expiredSeats) {
            seat.setStatus(SeatStatus.AVAILABLE);
            seat.setHeldAt(null);
            seatRepository.save(seat);

            // Cancel associated ticket
            ticketRepository.findBySeatId(seat.getId()).ifPresent(ticket -> {
                if (ticket.getStatus() == TicketStatus.PENDING) {
                    ticket.setStatus(TicketStatus.CANCELLED);
                    ticketRepository.save(ticket);
                }
            });
        }
    }

    private SeatDTO toDTO(Seat seat) {
        SeatDTO dto = new SeatDTO();
        dto.setId(seat.getId());
        dto.setSeatNumber(seat.getSeatNumber());
        dto.setStatus(seat.getStatus().name());
        return dto;
    }
}
