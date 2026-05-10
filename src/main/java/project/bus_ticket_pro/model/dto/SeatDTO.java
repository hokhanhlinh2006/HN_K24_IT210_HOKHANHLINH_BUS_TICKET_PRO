package project.bus_ticket_pro.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SeatDTO {

    private Long id;
    private String seatNumber;
    private String status;
}
