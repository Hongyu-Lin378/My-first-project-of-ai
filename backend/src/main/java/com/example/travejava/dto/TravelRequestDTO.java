package com.example.travejava.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TravelRequestDTO {
    @NotNull(message = "City cannot be null")
    private String city;
    @NotNull(message = "Days cannot be null")
    @Min(value = 1, message = "Days cannot be less than 1")
    @Max(value = 30, message = "Days cannot be more than 30")
    private Integer days;
    @NotNull(message = "Budget cannot be null")
    @DecimalMin(value="100", message="Budget cannot be less than 100")
    private Double budget;
}
