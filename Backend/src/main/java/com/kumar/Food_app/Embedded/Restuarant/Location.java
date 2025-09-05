package com.kumar.Food_app.Embedded.Restuarant;



import com.kumar.Food_app.Entity.Country;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Embeddable
public class Location {
    private String address;
    private String city;
    private Integer cityId;
    private String locality;
    private String localityVerbose;
    private String zipcode;

    @ManyToOne
    @JoinColumn(name = "country_id")
    private Country country;

    @Embedded
    private Point point;

}
