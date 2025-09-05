package com.kumar.Food_app.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.kumar.Food_app.Entity.Country;

@Repository
public interface CountryRepo extends JpaRepository<Country, Long> {
}
