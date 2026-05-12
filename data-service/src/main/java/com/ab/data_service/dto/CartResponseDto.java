package com.ab.data_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartResponseDto {

    private String cartId;
    private int itemCount;
    private double grandTotal;
    private double totalDiscount;
    private List<CartItemDto> items;


}
