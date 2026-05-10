package project.bus_ticket_pro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import project.bus_ticket_pro.model.entity.Trip;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {

    @Query("SELECT t FROM Trip t JOIN FETCH t.route r JOIN FETCH r.departure JOIN FETCH r.destination JOIN FETCH t.bus " +
           "WHERE r.departure.id = :departureId AND r.destination.id = :destinationId " +
           "AND t.departureTime BETWEEN :startTime AND :endTime " +
           "ORDER BY t.departureTime ASC")
    List<Trip> searchTrips(@Param("departureId") Long departureId,
                           @Param("destinationId") Long destinationId,
                           @Param("startTime") LocalDateTime startTime,
                           @Param("endTime") LocalDateTime endTime);
}
