package com.kumar.Food_app.DTO;

import java.util.List;

import lombok.Data;

@Data
public class PointDTO {
    private String type;
    private List<Double> coordinates;
}
