package project.bus_ticket_pro.service;

import project.bus_ticket_pro.model.dto.BookingDTO;
import project.bus_ticket_pro.model.dto.TicketDTO;

import java.util.List;

public interface TicketService {
    TicketDTO bookTicket(BookingDTO dto, String username);
    TicketDTO searchTicket(String ticketCode, String phone);
    List<TicketDTO> findByUserId(Long userId);
    List<TicketDTO> findPendingTickets();
    void confirmTicket(Long ticketId);
    void cancelTicketByStaff(Long ticketId);
    void cancelTicketByPassenger(Long ticketId, String username);
}
