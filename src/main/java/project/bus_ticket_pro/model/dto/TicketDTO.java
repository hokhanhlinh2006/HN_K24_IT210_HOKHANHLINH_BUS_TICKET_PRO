package project.bus_ticket_pro.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class TicketDTO {

    private Long id;
    private String ticketCode;
    private String passengerName;
    private String passengerPhone;
    private String departureName;
    private String destinationName;
    private String busInfo;
    private String seatNumber;
    private LocalDateTime departureTime;
    private BigDecimal totalPrice;
    private String status;
    private LocalDateTime bookedAt;
    private boolean canCancel;
}
