package project.bus_ticket_pro.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.bus_ticket_pro.model.dto.BookingDTO;
import project.bus_ticket_pro.model.dto.TicketDTO;
import project.bus_ticket_pro.model.entity.*;
import project.bus_ticket_pro.repository.SeatRepository;
import project.bus_ticket_pro.repository.TicketRepository;
import project.bus_ticket_pro.repository.TripRepository;
import project.bus_ticket_pro.repository.UserRepository;
import project.bus_ticket_pro.service.TicketService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final SeatRepository seatRepository;
    private final TripRepository tripRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public TicketDTO bookTicket(BookingDTO dto, String username) {
        Seat seat = seatRepository.findByIdForUpdate(dto.getSeatId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ghế"));

        if (seat.getStatus() != SeatStatus.AVAILABLE) {
            throw new RuntimeException("Ghế đã được đặt hoặc đang giữ chỗ. Vui lòng chọn ghế khác.");
        }

        Trip trip = tripRepository.findById(dto.getTripId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chuyến xe"));

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        // Update seat status to PENDING
        seat.setStatus(SeatStatus.PENDING);
        seat.setHeldAt(LocalDateTime.now());
        seatRepository.save(seat);

        // Generate ticket code
        String ticketCode = generateTicketCode();

        // Create ticket
        Ticket ticket = new Ticket();
        ticket.setTicketCode(ticketCode);
        ticket.setPassengerName(dto.getPassengerName());
        ticket.setPassengerPhone(dto.getPassengerPhone());
        ticket.setTrip(trip);
        ticket.setSeat(seat);
        ticket.setUser(user);
        ticket.setTotalPrice(trip.getPrice());
        ticket.setStatus(TicketStatus.PENDING);
        ticket.setBookedAt(LocalDateTime.now());
        ticketRepository.save(ticket);

        return toDTO(ticket);
    }

    @Override
    public TicketDTO searchTicket(String ticketCode, String phone) {
        Ticket ticket = ticketRepository.findByTicketCodeAndPassengerPhone(ticketCode, phone)
                .orElse(null);
        return ticket != null ? toDTO(ticket) : null;
    }

    @Override
    public List<TicketDTO> findByUserId(Long userId) {
        return ticketRepository.findByUserId(userId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<TicketDTO> findPendingTickets() {
        return ticketRepository.findByStatus(TicketStatus.PENDING).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void confirmTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vé"));

        if (ticket.getStatus() != TicketStatus.PENDING) {
            throw new RuntimeException("Chỉ có thể xác nhận vé ở trạng thái PENDING");
        }

        ticket.setStatus(TicketStatus.PAID);
        ticketRepository.save(ticket);

        Seat seat = ticket.getSeat();
        seat.setStatus(SeatStatus.BOOKED);
        seat.setHeldAt(null);
        seatRepository.save(seat);
    }

    @Override
    @Transactional
    public void cancelTicketByStaff(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vé"));

        ticket.setStatus(TicketStatus.CANCELLED);
        ticketRepository.save(ticket);

        // Release the seat
        Seat seat = ticket.getSeat();
        seat.setStatus(SeatStatus.AVAILABLE);
        seat.setHeldAt(null);
        seatRepository.save(seat);
    }

    @Override
    @Transactional
    public void cancelTicketByPassenger(Long ticketId, String username) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vé"));

        // Verify ownership
        if (ticket.getUser() == null || !ticket.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Bạn không có quyền hủy vé này");
        }

        if (ticket.getStatus() == TicketStatus.CANCELLED) {
            throw new RuntimeException("Vé đã được hủy trước đó");
        }

        // Check 12-hour rule
        LocalDateTime departureTime = ticket.getTrip().getDepartureTime();
        if (LocalDateTime.now().plusHours(12).isAfter(departureTime)) {
            throw new RuntimeException("Chỉ có thể hủy vé trước 12 tiếng so với giờ khởi hành");
        }

        ticket.setStatus(TicketStatus.CANCELLED);
        ticketRepository.save(ticket);

        Seat seat = ticket.getSeat();
        seat.setStatus(SeatStatus.AVAILABLE);
        seat.setHeldAt(null);
        seatRepository.save(seat);
    }

    private String generateTicketCode() {
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String random = UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        return "BTP" + date + "-" + random;
    }

    private TicketDTO toDTO(Ticket ticket) {
        TicketDTO dto = new TicketDTO();
        dto.setId(ticket.getId());
        dto.setTicketCode(ticket.getTicketCode());
        dto.setPassengerName(ticket.getPassengerName());
        dto.setPassengerPhone(ticket.getPassengerPhone());
        dto.setTotalPrice(ticket.getTotalPrice());
        dto.setStatus(ticket.getStatus().name());
        dto.setBookedAt(ticket.getBookedAt());

        Trip trip = ticket.getTrip();
        if (trip != null) {
            dto.setDepartureTime(trip.getDepartureTime());
            Route route = trip.getRoute();
            if (route != null) {
                dto.setDepartureName(route.getDeparture().getName());
                dto.setDestinationName(route.getDestination().getName());
            }
            Bus bus = trip.getBus();
            if (bus != null) {
                dto.setBusInfo(bus.getLicensePlate() + " - " + bus.getBusType());
            }
        }

        Seat seat = ticket.getSeat();
        if (seat != null) {
            dto.setSeatNumber(seat.getSeatNumber());
        }

        // Check if can cancel (12h before departure)
        if (ticket.getStatus() != TicketStatus.CANCELLED && trip != null) {
            dto.setCanCancel(LocalDateTime.now().plusHours(12).isBefore(trip.getDepartureTime()));
        }

        return dto;
    }
}
