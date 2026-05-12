package com.ab.cart_service.service;

import com.ab.cart_service.dto.AddItemRequestDto;
import com.ab.cart_service.dto.CartItemDto;
import com.ab.cart_service.dto.CartResponseDto;
import com.ab.cart_service.dto.UpdateItemRequestDto;

import java.util.List;

public interface CartService {
    CartResponseDto createCart();
    CartResponseDto getCart(String cartId);
    List<CartItemDto> getCartItems(String cartId);
    CartResponseDto addItemToCart(String cartId, AddItemRequestDto request);
    CartResponseDto updateItemQuantity(String cartId, String itemId, UpdateItemRequestDto request);
    CartResponseDto removeItem(String cartId, String itemId);
    CartResponseDto emptyCart(String cartId);
    void deleteCart(String cartId);
}