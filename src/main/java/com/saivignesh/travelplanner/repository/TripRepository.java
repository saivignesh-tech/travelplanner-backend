package com.saivignesh.travelplanner.repository;

import com.saivignesh.travelplanner.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    // Believe it or not, leaving this empty is all you need!
    // JpaRepository automatically gives us save(), delete(), and find() methods.
}
