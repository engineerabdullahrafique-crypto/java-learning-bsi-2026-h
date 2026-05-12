package com.ab.cart_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddItemRequestDto {

    @NotBlank(message = "Item ID must not be blank")
    private String itemId;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;
}
