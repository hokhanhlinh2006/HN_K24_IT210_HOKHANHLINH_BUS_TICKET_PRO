package project.bus_ticket_pro.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "buses")
@Getter
@Setter
@NoArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Biển số xe không được để trống")
    @Column(name = "license_plate", unique = true, nullable = false)
    private String licensePlate;

    @NotBlank(message = "Loại xe không được để trống")
    @Column(name = "bus_type", nullable = false)
    private String busType;

    @Min(value = 1, message = "Số ghế phải lớn hơn 0")
    @Column(name = "total_seats", nullable = false)
    private Integer totalSeats;

    private String brand;

    @Column(name = "driver_name")
    private String driverName;
}
