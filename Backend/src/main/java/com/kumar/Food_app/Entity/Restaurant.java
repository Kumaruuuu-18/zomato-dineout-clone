
package com.kumar.Food_app.Entity;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

import com.kumar.Food_app.Embedded.Restuarant.Location;
import com.kumar.Food_app.Embedded.Restuarant.UserRating;


@Data
@Table(name = "restaurants")
@Entity
public class Restaurant {

    @Id
    private Long id;

    @Column(nullable = false)
    private String name;
//Fields from the dataset
   
    private Integer averageCostForTwo;
    private String description; //There is no description field in the dataset
    private String currency;
    private String featuredImage;
    private Boolean hasOnlineDelivery;
    private Boolean hasTableBooking;
    private Boolean isDeliveringNow;
    private Integer priceRange;
    private String thumb;
    private String url;
    private String deeplink;
    private String bookUrl;
    private String orderDeeplink;
    private String orderUrl;
    private String photosUrl;
    private String menuUrl;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "restaurant_cuisines",
        joinColumns = @JoinColumn(name = "restaurant_id"),
        inverseJoinColumns = @JoinColumn(name = "cuisine_id")
    )
    private List<Cuisine> cuisines;
//Using it as elementCollection sometimes it is an List of establishments or it is an empty list.
// JPA creates a separate table with table name restaurant_establishments
    @ElementCollection
    @CollectionTable(name = "restaurant_establishments", joinColumns = @JoinColumn(name = "restaurant_id"))
    @Column(name = "establishment_type")
    private List<String> establishmentTypes;
//Part of restaurant table
    @Embedded
    private Location location;

    @Embedded
    private UserRating userRating;

    // Getters and setters
}



