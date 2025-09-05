package com.kumar.Food_app.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kumar.Food_app.DTO.CountryDTO;
import com.kumar.Food_app.Entity.Country;
import com.kumar.Food_app.Service.CountryService;



@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/countries")
public class CountryController {
    @Autowired
    private CountryService countryService;


    @GetMapping("/{id}")
    public ResponseEntity<Country> getCountryById(@PathVariable Long id){
        return ResponseEntity.ok(countryService.findById(id));
    }


    @GetMapping
    public ResponseEntity<List<String>> findAll() {
        return ResponseEntity.ok(countryService.findAll());
    }
    
}
