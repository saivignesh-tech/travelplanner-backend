package com.saivignesh.travelplanner.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trips")
@Data
@NoArgsConstructor
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // e.g., "Hyderabad to Tungnath Expedition"
    @Column(nullable = false)
    private String title; 

    // The unique code teammates use to sync to this trip (e.g., "DEC-HIMALAYA-26")
    @Column(unique = true, nullable = false)
    private String joinCode; 

    private LocalDate startDate;
    private LocalDate endDate;

    // The One-To-Many relationship linking this trip to its specific stops (Agra, Mathura, etc.)
    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItineraryItem> itineraryItems = new ArrayList<>();
    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL)
    private List<Expense> expenses;
}
