package edu.wgu.travel_web_application.repository;


import edu.wgu.travel_web_application.entity.ReservationEntity;
import org.springframework.data.repository.CrudRepository;

public interface ReservationRepository extends CrudRepository<ReservationEntity, Long> {
}