package com.kumar.Food_app.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kumar.Food_app.DTO.RestaurantDTO;
import com.kumar.Food_app.Entity.Restaurant;
import com.kumar.Food_app.Service.RestaurantService;

import jakarta.websocket.server.PathParam;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;


    @PostMapping("/add")
    public ResponseEntity<Restaurant> addRestaurant(@RequestBody RestaurantDTO restaurantDTO){
        return ResponseEntity.ok(restaurantService.addRestaurant(restaurantDTO));
    }

    @GetMapping("/findAllRestuarants")
    public ResponseEntity<List<Restaurant>> AllRestaurants(){
        return ResponseEntity.ok(restaurantService.AllRestaurants());
        
    }

    @GetMapping("/{id:\\d+}")
    public ResponseEntity<Restaurant> getRestaurantById(@PathVariable Long id){
        return ResponseEntity.ok((restaurantService.getRestaurantById(id)));
    }
    @GetMapping("/search")
   public ResponseEntity<List<Restaurant>> searchRestaurantByNameorDescription(@RequestParam String keyword){
        return ResponseEntity.ok(restaurantService.searchRestaurantByNameorDescription(keyword));
   }
    
    @GetMapping("/filter")
    public ResponseEntity<List<Restaurant>> filterRestaurants(
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String cuisine) {

        if (country != null) {
            return ResponseEntity.ok(restaurantService.findByCountryNameIgnoreCase(country));
        } else if (cuisine != null) {
            return ResponseEntity.ok(restaurantService.findByCuisines_NameIgnoreCase(cuisine));
      
        }
        else{
            return ResponseEntity.ok().build();
        }
          }

    @GetMapping
    public ResponseEntity<Page<Restaurant>> getFilteredRestaurants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) Integer minCost,
            @RequestParam(required = false) Integer maxCost,
            @RequestParam(required = false) Double lat,
            @RequestParam(required = false) Double lng,
            @RequestParam(required = false, defaultValue = "30") Double radiusKm,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Double rating
    ) {
        Page<Restaurant> result = restaurantService.getFilteredRestaurants(country, cuisine, minCost, maxCost, lat, lng, radiusKm, page, size, keyword, rating);

        return ResponseEntity.ok(result);
    }

    @GetMapping("/check")
    public ResponseEntity<Page<Restaurant>> getFilteredRestaurantsCheck(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String cuisines,
            @RequestParam(required = false) Integer minCost,
            @RequestParam(required = false) Integer maxCost,
            @RequestParam(required = false) Double lat,
            @RequestParam(required = false) Double lng,
            @RequestParam(required = false, defaultValue = "30") Double radiusKm,
            @RequestParam(required = false) String keyword
    ) {
        Page<Restaurant> result = restaurantService.getFilteredRestaurantsCheck(
                country, cuisines, minCost, maxCost, lat, lng, radiusKm, page, size , keyword
        );
        return ResponseEntity.ok(result);
    }
}
