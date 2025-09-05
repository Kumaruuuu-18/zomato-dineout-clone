package com.kumar.Food_app.Embedded.Restuarant;

import jakarta.persistence.*;
import lombok.Data;
@Data
@Embeddable
public class UserRating {
    private Double aggregateRating;
    private String ratingText;
    private String ratingColor;
    private Integer votes;

   
}

