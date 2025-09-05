package com.kumar.Food_app.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kumar.Food_app.Entity.Cuisine;

@Repository
public interface CuisineRepo extends JpaRepository<Cuisine,Long>{
    Optional<Cuisine> findByName(String name);
    

}
