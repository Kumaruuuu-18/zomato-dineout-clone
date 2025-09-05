package com.kumar.Food_app.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kumar.Food_app.DTO.CuisineDTO;
import com.kumar.Food_app.Entity.Cuisine;
import com.kumar.Food_app.Repo.CuisineRepo;

@Service
public class CuisineService {
    @Autowired
    private CuisineRepo cuisineRepo;

    public Cuisine getCuisineById(Long id){
        Optional<Cuisine> Box = cuisineRepo.findById(id);
        if(Box.isPresent()){ 
            return Box.get();
        }
        else{
            throw new RuntimeException("No cuisine found for this id " + id);
        }
    }

    public List<String> findAll(){
        List<Cuisine> all = cuisineRepo.findAll();
        List<String> allString = all.stream().map(cuisine -> cuisine.getName()).collect(Collectors.toList());
        return allString;
    } 

    public Cuisine save(String Cuisine){
        Cuisine c = new Cuisine();
        c.setName(Cuisine);
        return cuisineRepo.save(c);
    }
}
