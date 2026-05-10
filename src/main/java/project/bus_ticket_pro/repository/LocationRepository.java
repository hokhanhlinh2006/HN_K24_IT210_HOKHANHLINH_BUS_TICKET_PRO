package project.bus_ticket_pro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.bus_ticket_pro.model.entity.Location;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
}
