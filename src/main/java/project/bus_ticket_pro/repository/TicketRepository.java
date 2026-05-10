package project.bus_ticket_pro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import project.bus_ticket_pro.model.entity.Ticket;
import project.bus_ticket_pro.model.entity.TicketStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    @Query("SELECT t FROM Ticket t JOIN FETCH t.trip tr JOIN FETCH tr.route r " +
           "JOIN FETCH r.departure JOIN FETCH r.destination JOIN FETCH tr.bus JOIN FETCH t.seat " +
           "WHERE t.ticketCode = :ticketCode AND t.passengerPhone = :phone")
    Optional<Ticket> findByTicketCodeAndPassengerPhone(@Param("ticketCode") String ticketCode,
                                                       @Param("phone") String phone);

    List<Ticket> findByStatus(TicketStatus status);

    List<Ticket> findByUserId(Long userId);

    Optional<Ticket> findBySeatId(Long seatId);

    List<Ticket> findBySeatIdIn(List<Long> seatIds);
}
