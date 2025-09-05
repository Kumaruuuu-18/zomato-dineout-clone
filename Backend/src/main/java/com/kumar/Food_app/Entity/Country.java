package com.kumar.Food_app.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Country {
    @Id
    private Long id;
    @Column(nullable = false,unique = true)
    private String name;
}
