package com.kumar.Food_app.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "cuisines")
@Data
public class Cuisine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

}
