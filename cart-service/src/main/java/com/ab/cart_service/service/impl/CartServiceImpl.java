package com.ab.cart_service.service.impl;

import com.ab.cart_service.client.DataStoreClient;
import com.ab.cart_service.dto.*;
import com.ab.cart_service.exceptions.CartNotFoundException;
import com.ab.cart_service.exceptions.ItemNotAvailableException;
import com.ab.cart_service.exceptions.ItemNotFoundException;
import com.ab.cart_service.service.CartService;
import com.ab.cart_service.exceptions.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CartServiceImpl implements CartService {

    private final DataStoreClient dataStoreClient;

    public CartServiceImpl(DataStoreClient dataStoreClient) {
        this.dataStoreClient = dataStoreClient;
    }

    @Override
    public CartResponseDto createCart() {
        String cartId = UUID.randomUUID().toString();
        CartResponseDto newCart = new CartResponseDto(cartId, 0, 0.0, 0.0, new ArrayList<>());
        return dataStoreClient.saveCart(newCart);
    }

    @Override
    public CartResponseDto getCart(String cartId) {
        CartResponseDto cart = dataStoreClient.getCart(cartId);
        if (cart == null) {
            throw new CartNotFoundException("Cart not found with id " + cartId);
        }
        // The items are already included in the cart DTO from data-service.
        return cart;
    }

    @Override
    public List<CartItemDto> getCartItems(String cartId) {
        return dataStoreClient.getCartItems(cartId);
    }

    @Override
    public CartResponseDto addItemToCart(String cartId, AddItemRequestDto request) {
        // Check item exists
        ItemResponseDto item;
        try {
            item = dataStoreClient.getItemById(request.getItemId());
        } catch (CartNotFoundException e) { // data-service returns 404 for item not found, mapped to CartNotFoundException here; but we need ItemNotAvailableException
            throw new ItemNotAvailableException("Item not available: " + request.getItemId());
        }

        // Check if item already in cart
        List<CartItemDto> existingItems = dataStoreClient.getCartItems(cartId);
        boolean alreadyInCart = existingItems.stream()
                .anyMatch(ci -> ci.getItemId().equals(request.getItemId()));
        if (alreadyInCart) {
            throw new BadRequestException("Item already in cart. Use update to change quantity.");
        }

        // Build CartItemDto with full item details
        CartItemDto cartItem = new CartItemDto(
                item.getItemId(),
                request.getQuantity(),
                item.getUpc(),
                item.getColor(),
                item.getPrice(),
                item.getDiscount()
        );

        dataStoreClient.addItemToCart(cartId, cartItem);
        return recalculateAndUpdateCart(cartId);
    }

    @Override
    public CartResponseDto updateItemQuantity(String cartId, String itemId, UpdateItemRequestDto request) {
        // Verify item exists in cart
        List<CartItemDto> items = dataStoreClient.getCartItems(cartId);
        CartItemDto existing = items.stream()
                .filter(ci -> ci.getItemId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new ItemNotFoundException("Item not found in cart: " + itemId));

        // Create update dto with just itemId and quantity (other fields ignored by data-service)
        CartItemDto updateDto = new CartItemDto();
        updateDto.setItemId(itemId);
        updateDto.setQuantity(request.getQuantity());

        dataStoreClient.updateCartItem(cartId, itemId, updateDto);
        return recalculateAndUpdateCart(cartId);
    }

    @Override
    public CartResponseDto removeItem(String cartId, String itemId) {
        List<CartItemDto> items = dataStoreClient.getCartItems(cartId);
        boolean exists = items.stream().anyMatch(ci -> ci.getItemId().equals(itemId));
        if (!exists) {
            throw new ItemNotFoundException("Item not found in cart: " + itemId);
        }
        dataStoreClient.removeItemFromCart(cartId, itemId);
        return recalculateAndUpdateCart(cartId);
    }

    @Override
    public CartResponseDto emptyCart(String cartId) {
        dataStoreClient.clearCartItems(cartId);
        return recalculateAndUpdateCart(cartId);
    }

    @Override
    public void deleteCart(String cartId) {
        dataStoreClient.deleteCart(cartId);
    }

    private CartResponseDto recalculateAndUpdateCart(String cartId) {
        List<CartItemDto> items = dataStoreClient.getCartItems(cartId);
        int totalItemCount = 0;
        double grandTotal = 0.0;
        double totalDiscount = 0.0;

        for (CartItemDto item : items) {
            int qty = item.getQuantity();
            totalItemCount += qty;
            grandTotal += item.getPrice() * qty;
            totalDiscount += item.getDiscount() * qty;
        }

        CartResponseDto updatedCart = new CartResponseDto(cartId, totalItemCount, grandTotal, totalDiscount, null);
        dataStoreClient.updateCart(cartId, updatedCart);

        // Return full cart with items
        updatedCart.setItems(items);
        return updatedCart;
    }
}
