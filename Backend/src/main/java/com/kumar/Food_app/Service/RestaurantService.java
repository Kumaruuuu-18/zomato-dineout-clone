package com.kumar.Food_app.Service;

import java.lang.StackWalker.Option;
import java.util.List;
import java.util.Optional;
// import java.util.Optional;
import java.util.stream.Collectors;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.kumar.Food_app.DTO.RestaurantDTO;
import com.kumar.Food_app.Embedded.Restuarant.Location;
import com.kumar.Food_app.Embedded.Restuarant.Point;
import com.kumar.Food_app.Embedded.Restuarant.UserRating;
import com.kumar.Food_app.Entity.Cuisine;
import com.kumar.Food_app.Entity.Restaurant;
import com.kumar.Food_app.Repo.CountryRepo;
import com.kumar.Food_app.Repo.CuisineRepo;
import com.kumar.Food_app.Repo.RestaurantRepo;


@Service
public class RestaurantService {
    @Autowired
    private RestaurantRepo restaurantRepo;

    @Autowired
    private CountryRepo countryRepo;
    
    @Autowired
    private CuisineRepo cuisineRepo;

    public Restaurant RestaurantDTOtoEntity(RestaurantDTO dto) {
    Restaurant restaurant = new Restaurant();
    restaurant.setId(dto.getId());
    restaurant.setName(dto.getName());
    restaurant.setAverageCostForTwo(dto.getAverageCostForTwo());
    restaurant.setDescription(dto.getDescription());
    restaurant.setCurrency(dto.getCurrency());
    restaurant.setFeaturedImage(dto.getFeaturedImage());
    restaurant.setHasOnlineDelivery(dto.getHasOnlineDelivery());
    restaurant.setHasTableBooking(dto.getHasTableBooking());
    restaurant.setIsDeliveringNow(dto.getIsDeliveringNow());
    restaurant.setPriceRange(dto.getPriceRange());
    restaurant.setThumb(dto.getThumb());
    restaurant.setUrl(dto.getUrl());
    restaurant.setDeeplink(dto.getDeeplink());
    restaurant.setBookUrl(dto.getBookUrl());
    restaurant.setOrderDeeplink(dto.getOrderDeeplink());
    restaurant.setOrderUrl(dto.getOrderUrl());
    restaurant.setPhotosUrl(dto.getPhotosUrl());
    restaurant.setMenuUrl(dto.getMenuUrl());

    // Set Location (if needed)
    if (dto.getLocation() != null) {
        Location location = new Location();
        location.setAddress(dto.getLocation().getAddress());
        location.setCity(dto.getLocation().getCity());
        location.setCityId(dto.getLocation().getCityId());
        location.setCountry(countryRepo.findById(dto.getLocation().getCountryId()).get());
        location.setLocality(dto.getLocation().getLocality());
        location.setLocalityVerbose(dto.getLocation().getLocalityVerbose());
        location.setZipcode(dto.getLocation().getZipcode());

        if (dto.getLocation().getPoint() != null) {
            Point point = new Point();
            point.setType(dto.getLocation().getPoint().getType());
            point.setCoordinates(dto.getLocation().getPoint().getCoordinates());
            location.setPoint(point);
        }

        restaurant.setLocation(location);
    }

    // Set UserRating
    if (dto.getUserRating() != null) {
        UserRating rating = new UserRating();
        rating.setAggregateRating(dto.getUserRating().getAggregateRating());
        rating.setRatingText(dto.getUserRating().getRatingText());
        rating.setRatingColor(dto.getUserRating().getRatingColor());
        rating.setVotes(dto.getUserRating().getVotes());
        restaurant.setUserRating(rating);
    }

    // Set Establishments
    restaurant.setEstablishmentTypes(dto.getEstablishmentTypes());

    // Set Cuisines
    if (dto.getCuisines() != null) {
        List<Cuisine> cuisines = dto.getCuisines().stream()
        .map(name -> cuisineRepo.findByName(name)
            .orElseThrow(() -> new RuntimeException("Cuisine not found: " + name)))
        .collect(Collectors.toList());

    restaurant.setCuisines(cuisines);
    }

    return restaurant;
}

   

    public Restaurant addRestaurant(RestaurantDTO restaurantDTO) {
        
        Restaurant restaurant = RestaurantDTOtoEntity(restaurantDTO);
        return restaurantRepo.save(restaurant);       
    }

    public List<Restaurant> AllRestaurants(){
        return restaurantRepo.findAll();
    }

   public Restaurant getRestaurantById(Long id) {
    return restaurantRepo.findById(id)
        .orElseThrow(() -> new RuntimeException("Restaurant not found with ID: " + id));
    }

    public List<Restaurant> searchRestaurantByNameorDescription(String keyword){

        return restaurantRepo.searchByNameOrDescription(keyword);
    }

    public List<Restaurant> findByCountryNameIgnoreCase(String name) {
        return restaurantRepo.findByCountryNameIgnoreCase(name);
    }

    public List<Restaurant> findByCuisines_NameIgnoreCase(String name){
        Optional<List<Restaurant>> Box = restaurantRepo.findByCuisines_NameIgnoreCase(name);
        if(Box.isPresent()) return Box.get();
        else{
            throw new RuntimeException("No restaurant found for the Cuisine :" + name);
        }

    }
    private double haversine(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Earth radius in KM
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }



    public Page<Restaurant> getFilteredRestaurants(
        String country,
        String cuisine,
        Integer minCost,
        Integer maxCost,
        Double lat,
        Double lng,
        Double radiusKm,
        int page,
        int size,
        String keyword,
        Double rating
        ){
            Pageable pageable = PageRequest.of(page, size);

            if (country != null) {
                country = country.toLowerCase();
            }
            if (keyword != null) {
                keyword = keyword.toLowerCase();
            }
            if(cuisine!= null){
                cuisine = cuisine.toLowerCase();
            }

            System.out.println(cuisine);
            System.out.println("r" +radiusKm);
            if(cuisine!=null && cuisine.equalsIgnoreCase("")) cuisine = null;
            if(keyword!=null && keyword.equalsIgnoreCase("")) keyword = null;
         

            List<Restaurant> preFiltered = restaurantRepo.findByFiltersWithoutPagenation(country, cuisine, minCost, maxCost,keyword,rating).stream()
                            .filter(r -> {
                    if (lat == null || lng == null || radiusKm == null) return true;

                    // Safely check presence of coordinates
                    if (r.getLocation() == null || r.getLocation().getPoint() == null) return false;
                    List<Double> coords = r.getLocation().getPoint().getCoordinates();
                    if (coords == null || coords.size() < 2) return false;

                    double restaurantLat = coords.get(1);
                    double restaurantLng = coords.get(0);
                    double distance = haversine(lat, lng, restaurantLat, restaurantLng);
                System.out.println(distance);
                System.out.println((distance <= radiusKm) + "radius " + radiusKm);
                    return distance <= radiusKm;
                })
                .toList();

                System.out.println(preFiltered.size() + "--size");
            // 3. Apply pagination on final result
            int start = Math.min(page * size, preFiltered.size());
            int end = Math.min(start + size, preFiltered.size());

            return new PageImpl<>(
                preFiltered.subList(start, end),  //content
                pageable,   //metadata
                preFiltered.size() //size
            );
        }
        
//checkkkkk


        public Page<Restaurant> getFilteredRestaurantsCheck(
        String country,
        String cuisines,
        Integer minCost,
        Integer maxCost,
        Double lat,
        Double lng,
        Double radiusKm,
        int page,
        int size,
        String keyword,
        Double rating
        ){
            Pageable pageable = PageRequest.of(page, size);
            if (country != null) {
                country = country.toLowerCase();
            }
            if (keyword != null) {
                keyword = keyword.toLowerCase();
            }
            return restaurantRepo.findByFiltersCheck(country, cuisines, minCost, maxCost, keyword,rating, pageable);

        }

}
