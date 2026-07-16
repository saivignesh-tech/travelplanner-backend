package com.saivignesh.travelplanner.repository;

import com.saivignesh.travelplanner.model.ItineraryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItineraryItemRepository extends JpaRepository<ItineraryItem, Long> {
}
