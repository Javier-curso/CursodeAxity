package com.park.dinosaur_park.repository;

import com.park.dinosaur_park.model.visit.Tourist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TouristRepository extends JpaRepository<Tourist, Long> {


}
