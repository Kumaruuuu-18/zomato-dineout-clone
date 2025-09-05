package com.kumar.Food_app.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kumar.Food_app.Entity.Cuisine;
import com.kumar.Food_app.Service.CuisineService;

import jakarta.websocket.server.PathParam;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/cuisines")
public class CuisineController {
    @Autowired
    private CuisineService cuisineService;

    @GetMapping
    public ResponseEntity<List<String>> findAll() {
        return ResponseEntity.ok(cuisineService.findAll());
    }
    

    @GetMapping("/{id}")
    public ResponseEntity<Cuisine> getCuisineById( @PathVariable Long id){
        return ResponseEntity.ok(cuisineService.getCuisineById(id));
    }

    @PostMapping
    public ResponseEntity<Cuisine> addCuisine(@RequestParam String Cuisine){
        return ResponseEntity.ok(cuisineService.save(Cuisine));
    }
    
    
}
