package com.saivignesh.travelplanner.controller;

import com.saivignesh.travelplanner.model.ItineraryItem;
import com.saivignesh.travelplanner.model.Trip;
import com.saivignesh.travelplanner.repository.ItineraryItemRepository;
import com.saivignesh.travelplanner.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trips/{tripId}/itinerary")
public class ItineraryController {

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private ItineraryItemRepository itineraryRepository;

    @PostMapping
    public ItineraryItem addStopToTrip(@PathVariable Long tripId, @RequestBody ItineraryItem item) {
        // 1. Find the parent trip by its ID (like the ID: 1 you just created)
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        // 2. Connect this specific stop to that trip
        item.setTrip(trip);

        // 3. Save the stop to the PostgreSQL database
        return itineraryRepository.save(item);
    }
}