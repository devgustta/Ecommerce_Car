package com.example.EcommerceCar.model.dtos;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductUpdateDTO {

    private Long id;

    @NotBlank
    private String name;

    private Double price;

}
