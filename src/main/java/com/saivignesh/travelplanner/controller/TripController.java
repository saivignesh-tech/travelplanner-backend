package com.saivignesh.travelplanner.controller;

import com.saivignesh.travelplanner.model.Trip;
import com.saivignesh.travelplanner.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    @Autowired
    private TripRepository tripRepository;

    // This creates a new trip in the database
    @PostMapping
    public Trip createTrip(@RequestBody Trip trip) {
        return tripRepository.save(trip);
    }

    // This fetches all trips from the database
    @GetMapping
    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }
    @GetMapping("/{id}")
public ResponseEntity<Trip> getTripById(@PathVariable Long id) {
    return tripRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}
}