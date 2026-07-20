package com.saivignesh.travelplanner.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.saivignesh.travelplanner.model.Expense;
import com.saivignesh.travelplanner.model.Trip;
import com.saivignesh.travelplanner.repository.ExpenseRepository;
import com.saivignesh.travelplanner.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.saivignesh.travelplanner.service.ExpenseService;
import java.util.Map;
import java.util.List;

@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/api/trips/{tripId}/expenses")
public class ExpenseController {
    // ... your existing code ...

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private ExpenseRepository expenseRepository;
    @Autowired
    private ExpenseService expenseService;

    // Log a new expense for this specific trip
    @PostMapping
    public Expense addExpense(@PathVariable Long tripId, @RequestBody Expense expense) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));
        
        expense.setTrip(trip);
        return expenseRepository.save(expense);
    }

    // See all expenses for a specific trip
    @GetMapping
    public List<Expense> getTripExpenses(@PathVariable Long tripId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));
        
        return trip.getExpenses(); 

    }
    // Delete a specific expense by its ID
    @DeleteMapping("/{expenseId}")
    public String deleteExpense(@PathVariable Long tripId, @PathVariable Long expenseId) {
        expenseRepository.deleteById(expenseId);
        return "Expense successfully deleted!";

    }
    // Endpoint to calculate the final trip split
    @GetMapping("/settle")
    public Map<String, Object> getTripSettlement(@PathVariable Long tripId) {
        return expenseService.calculateTripSplit(tripId);
    }
}