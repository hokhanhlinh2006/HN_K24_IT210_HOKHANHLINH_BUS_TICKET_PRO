package project.bus_ticket_pro.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class TripDTO {

    private Long id;

    @NotNull(message = "Tuyến đường không được để trống")
    private Long routeId;

    @NotNull(message = "Xe không được để trống")
    private Long busId;

    @NotNull(message = "Thời gian khởi hành không được để trống")
    private LocalDateTime departureTime;

    @Positive(message = "Giá vé phải lớn hơn 0")
    private BigDecimal price;

    // Display fields
    private String departureName;
    private String destinationName;
    private String busInfo;
    private Double distanceKm;
    private Integer availableSeats;
}
