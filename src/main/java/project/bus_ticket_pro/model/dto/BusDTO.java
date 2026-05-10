package project.bus_ticket_pro.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BusDTO {

    private Long id;

    @NotBlank(message = "Biển số xe không được để trống")
    private String licensePlate;

    @NotBlank(message = "Loại xe không được để trống")
    private String busType;

    @Min(value = 1, message = "Số ghế phải lớn hơn 0")
    private Integer totalSeats;

    private String brand;

    private String driverName;
}
