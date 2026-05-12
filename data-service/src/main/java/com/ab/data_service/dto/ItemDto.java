package com.ab.data_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemDto {

    private String itemId;

    @Positive(message = "UPC must be a positive number")
    private long upc;

    @NotBlank(message = "Color must not be blank")
    private String color;

    @Positive(message = "Price must be positive")
    private double price;

    @PositiveOrZero(message = "Discount must be zero or positive")
    private double discount;


}