package edu.wgu.travel_web_application.repository;

import java.util.List;

import edu.wgu.travel_web_application.entity.RoomEntity;
import org.springframework.data.repository.CrudRepository;



public interface RoomRepository extends CrudRepository<RoomEntity, Long> {

	//RoomEntity findById(Long id);
}
