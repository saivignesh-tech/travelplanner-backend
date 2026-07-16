package com.saivignesh.travelplanner.service;

import com.saivignesh.travelplanner.model.Expense;
import com.saivignesh.travelplanner.model.Trip;
import com.saivignesh.travelplanner.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    @Autowired
    private TripRepository tripRepository;

    public Map<String, Object> calculateTripSplit(Long tripId) {
        // 1. Get the trip from the database
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        // 2. Get all the expenses logged so far
        List<Expense> expenses = trip.getExpenses();
        double totalCost = 0;

        // 3. Add up the total cost
        for (Expense expense : expenses) {
            totalCost += expense.getAmount().doubleValue();
        }

        // 4. Divide by the 4 team members (You, Harsha, Naresh, Mitti)
        double costPerPerson = totalCost / 4.0;

        // 5. Package the results into a neat JSON format
        Map<String, Object> settlement = new HashMap<>();
        settlement.put("totalTripCost", totalCost);
        settlement.put("costPerPerson", costPerPerson);
        settlement.put("groupSize", 4);

        return settlement;
    }
}