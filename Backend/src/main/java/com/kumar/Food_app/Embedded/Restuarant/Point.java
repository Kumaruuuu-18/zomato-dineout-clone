package com.kumar.Food_app.Embedded.Restuarant;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Data
@Embeddable
public class Point {
    private String type; // Meantioned as "Point" in dataset

    @ElementCollection
    @CollectionTable(name = "location_coordinates", joinColumns = @JoinColumn(name = "restaurant_id"))
    private List<Double> coordinates;

}

