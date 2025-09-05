package com.kumar.Food_app.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class LocationDTO {
    private String address;
    private String city;

    @JsonProperty("city_id")
    private Integer cityId;

    @JsonProperty("country_id")
    private Long countryId;
    private String locality;
    @JsonProperty("locality_verbose")
    private String localityVerbose;
    private String zipcode;
    private PointDTO point;
}
