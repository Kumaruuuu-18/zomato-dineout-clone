
package com.kumar.Food_app.DataLoader;
import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.kumar.Food_app.DTO.RestaurantDTO;
import com.kumar.Food_app.Service.RestaurantService;




@Component

public class RestaurantDataLoader implements CommandLineRunner {

    @Autowired
    private RestaurantService restaurantService;

    @Override
    public void run(String... args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("src/main/resources/restaurants_cleaned.json");
        RestaurantDTO[] restaurants = mapper.readValue(file, RestaurantDTO[].class);

        for (RestaurantDTO dto : restaurants) {
            try {
                restaurantService.addRestaurant(dto);
            } catch (Exception e) {
                System.out.println(dto.getLocation().getCountryId());
                System.out.println("Failed to load restaurant ID: " + dto.getId() + " - " + e.getMessage());
            }
        }

        System.out.println("Restaurant data load complete.");
    }
}
