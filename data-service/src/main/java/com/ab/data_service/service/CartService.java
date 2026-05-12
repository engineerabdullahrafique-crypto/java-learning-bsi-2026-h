package com.ab.data_service.service;

import com.ab.data_service.dto.CartItemDto;
import com.ab.data_service.dto.ShoppingCartDto;

import java.util.List;

public interface CartService {
    ShoppingCartDto saveCart(ShoppingCartDto cartDto);

    ShoppingCartDto getCart(String cartId);

    void updateCart(String cartId, ShoppingCartDto cartDto);

    void deleteCart(String cartId);

    void clearCartItems(String cartId);

    CartItemDto addItemToCart(String cartId, CartItemDto cartItemDto);

    CartItemDto updateCartItem(String cartId, String itemId, CartItemDto cartItemDto);

    void removeItemFromCart(String cartId, String itemId);

    List<CartItemDto> getCartItems(String cartId);
}
