package project.bus_ticket_pro.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BookingDTO {

    @NotNull(message = "Chuyến xe không được để trống")
    private Long tripId;

    @NotNull(message = "Ghế không được để trống")
    private Long seatId;

    @NotBlank(message = "Tên hành khách không được để trống")
    private String passengerName;

    @NotBlank(message = "Số điện thoại không được để trống")
    private String passengerPhone;
}
