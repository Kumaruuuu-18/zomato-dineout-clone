package com.kumar.Food_app.Service;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.kumar.Food_app.DTO.CountryDTO;
import com.kumar.Food_app.Entity.Country;
import com.kumar.Food_app.Repo.CountryRepo;

@Service
public class CountryService {
    @Autowired
    private CountryRepo countryRepo;


    public Country findById(Long id){
        Optional<Country> Box = countryRepo.findById(id);
        if(Box.isPresent()){ 
            return Box.get();
        }
        else{
            throw new RuntimeException("No Country found for this id " + id);
        }
    }


    public List<String> findAll() {
        List<Country> all = countryRepo.findAll();
        List<String> allCoNames = all.stream().map(country->country.getName()).collect(Collectors.toList());
        return allCoNames;
        
    }


}
