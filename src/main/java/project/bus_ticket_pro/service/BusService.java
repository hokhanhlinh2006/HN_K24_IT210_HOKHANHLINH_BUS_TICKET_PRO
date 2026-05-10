package project.bus_ticket_pro.service;

import project.bus_ticket_pro.model.dto.BusDTO;

import java.util.List;

public interface BusService {
    List<BusDTO> findAll();
    BusDTO findById(Long id);
    void create(BusDTO dto);
    void update(Long id, BusDTO dto);
    void delete(Long id);
}
