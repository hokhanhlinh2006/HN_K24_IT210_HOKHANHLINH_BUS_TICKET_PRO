package project.bus_ticket_pro.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.bus_ticket_pro.model.dto.BusDTO;
import project.bus_ticket_pro.model.entity.Bus;
import project.bus_ticket_pro.repository.BusRepository;
import project.bus_ticket_pro.service.BusService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BusServiceImpl implements BusService {

    private final BusRepository busRepository;

    @Override
    public List<BusDTO> findAll() {
        return busRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BusDTO findById(Long id) {
        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy xe"));
        return toDTO(bus);
    }

    @Override
    public void create(BusDTO dto) {
        if (busRepository.existsByLicensePlate(dto.getLicensePlate())) {
            throw new RuntimeException("Biển số xe đã tồn tại");
        }
        Bus bus = new Bus();
        bus.setLicensePlate(dto.getLicensePlate());
        bus.setBusType(dto.getBusType());
        bus.setTotalSeats(dto.getTotalSeats());
        bus.setBrand(dto.getBrand());
        bus.setDriverName(dto.getDriverName());
        busRepository.save(bus);
    }

    @Override
    public void update(Long id, BusDTO dto) {
        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy xe"));
        bus.setLicensePlate(dto.getLicensePlate());
        bus.setBusType(dto.getBusType());
        bus.setTotalSeats(dto.getTotalSeats());
        bus.setBrand(dto.getBrand());
        bus.setDriverName(dto.getDriverName());
        busRepository.save(bus);
    }

    @Override
    public void delete(Long id) {
        busRepository.deleteById(id);
    }

    private BusDTO toDTO(Bus bus) {
        BusDTO dto = new BusDTO();
        dto.setId(bus.getId());
        dto.setLicensePlate(bus.getLicensePlate());
        dto.setBusType(bus.getBusType());
        dto.setTotalSeats(bus.getTotalSeats());
        dto.setBrand(bus.getBrand());
        dto.setDriverName(bus.getDriverName());
        return dto;
    }
}
