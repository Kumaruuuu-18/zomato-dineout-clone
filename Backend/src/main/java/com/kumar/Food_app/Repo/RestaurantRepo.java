package com.kumar.Food_app.Repo;

import java.util.List;
import java.util.Optional;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.kumar.Food_app.Entity.Restaurant;

@Repository
public interface RestaurantRepo extends JpaRepository<Restaurant,Long>  {

    // List<Restaurant> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String keyword);
    @Query("SELECT r FROM Restaurant r WHERE LOWER(r.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(r.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Restaurant> searchByNameOrDescription(@Param("keyword") String keyword);


    Optional<List<Restaurant>> findByCuisines_NameIgnoreCase(String name);

    @Query("SELECT r FROM Restaurant r WHERE LOWER(r.location.country.name) = LOWER(:name)")
    List<Restaurant> findByCountryNameIgnoreCase(@Param("name") String name);


    @Query("""
    SELECT DISTINCT r FROM Restaurant r
    LEFT JOIN r.cuisines c
    WHERE
        (:country IS NULL OR LOWER(r.location.country.name) = :country)
        AND (:minCost IS NULL OR r.averageCostForTwo >= :minCost)
        AND (:maxCost IS NULL OR r.averageCostForTwo <= :maxCost)
        AND (:keyword IS NULL OR LOWER(r.name) LIKE CONCAT('%', CAST(:keyword AS string), '%'))
        AND (:cuisineName IS NULL OR LOWER(c.name) = :cuisineName)
        
""")
    Page<Restaurant> findByFilters(
        @Param("country") String country,
        @Param("cuisineName") String cuisineName,
        @Param("minCost") Integer minCost,
        @Param("maxCost") Integer maxCost,
        @Param("keyword") String keyword,
        Pageable pageable
    );
//without pagenation
 @Query("""
    SELECT DISTINCT r FROM Restaurant r
    LEFT JOIN r.cuisines c
    WHERE
        (:country IS NULL OR LOWER(r.location.country.name) = :country)
        AND (:minCost IS NULL OR r.averageCostForTwo >= :minCost)
        AND (:maxCost IS NULL OR r.averageCostForTwo <= :maxCost)
        AND (:keyword IS NULL OR LOWER(r.name) LIKE CONCAT('%', CAST(:keyword AS string), '%'))
        AND (:cuisineName IS NULL OR LOWER(c.name) = :cuisineName)
        AND (:rating IS NULL OR r.userRating.aggregateRating >= :rating)
""")
List<Restaurant> findByFiltersWithoutPagenation(
    @Param("country") String country,
    @Param("cuisineName") String cuisineName,  
    @Param("minCost") Integer minCost,
    @Param("maxCost") Integer maxCost,
    @Param("keyword") String keyword,
    @Param("rating") Double rating
);




    @Query("""
    SELECT DISTINCT r FROM Restaurant r
    LEFT JOIN r.cuisines c
    WHERE
        (:country IS NULL OR LOWER(r.location.country.name) = :country)
        AND (:minCost IS NULL OR r.averageCostForTwo >= :minCost)
        AND (:maxCost IS NULL OR r.averageCostForTwo <= :maxCost)
        AND (:keyword IS NULL OR LOWER(r.name) LIKE CONCAT('%', CAST(:keyword AS string), '%'))
        AND (:cuisineName IS NULL OR LOWER(c.name) = :cuisineName)
        AND (:rating IS NULL OR r.userRating.aggregateRating >= :rating)
""")
Page<Restaurant> findByFiltersCheck(
    @Param("country") String country,
    @Param("cuisineName") String cuisineName,
    @Param("minCost") Integer minCost,
    @Param("maxCost") Integer maxCost,
    @Param("keyword") String keyword,
    @Param("rating") Double rating,
    Pageable pageable
);

}
