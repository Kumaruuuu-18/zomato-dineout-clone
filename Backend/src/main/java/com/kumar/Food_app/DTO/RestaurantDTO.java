package com.kumar.Food_app.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class RestaurantDTO {
    private Long id;
    private String name;
    @JsonProperty("average_cost_for_two")
    private Integer averageCostForTwo;
    private String description;
    private String currency;
    @JsonProperty("featured_image")
    private String featuredImage;
    @JsonProperty("has_online_delivery")
    private Boolean hasOnlineDelivery;
    @JsonProperty("has_table_booking")
    private Boolean hasTableBooking;
    @JsonProperty("is_delivering_now")
    private Boolean isDeliveringNow;
    @JsonProperty("price_range")
    private Integer priceRange;
    private String thumb;
    private String url;
    private String deeplink;
    @JsonProperty("book_url")
    private String bookUrl;
    @JsonProperty("order_deeplink")
    private String orderDeeplink;
    @JsonProperty("order_url")
    private String orderUrl;
    @JsonProperty("photos_url")
    private String photosUrl;
    @JsonProperty("menu_url")
    private String menuUrl;


    private List<String> cuisines;
    private List<String> establishmentTypes;
   
    private LocationDTO location;
    @JsonProperty("user_rating")
    private UserRatingDTO userRating;
}
