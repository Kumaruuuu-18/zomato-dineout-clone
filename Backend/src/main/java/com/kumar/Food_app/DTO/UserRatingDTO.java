package com.kumar.Food_app.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class UserRatingDTO {
    @JsonProperty("aggregate_rating")
    private Double aggregateRating;
    @JsonProperty("rating_text")
    private String ratingText;
    @JsonProperty("rating_color")
    private String ratingColor;
    private Integer votes;
}
