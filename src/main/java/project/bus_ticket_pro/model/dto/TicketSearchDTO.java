package project.bus_ticket_pro.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TicketSearchDTO {

    @NotBlank(message = "Mã vé không được để trống")
    private String ticketCode;

    @NotBlank(message = "Số điện thoại không được để trống")
    private String phone;
}
