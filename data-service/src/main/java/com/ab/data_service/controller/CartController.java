package com.ab.data_service.controller;

import com.ab.data_service.dto.ApiResponseDto;
import com.ab.data_service.dto.CartItemDto;
import com.ab.data_service.dto.ShoppingCartDto;
import com.ab.data_service.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/data/carts")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping
    public ResponseEntity<ApiResponseDto> saveCart(@Valid @RequestBody ShoppingCartDto cartDto) {
        ShoppingCartDto saved = cartService.saveCart(cartDto);
        ApiResponseDto response = new ApiResponseDto(true, "Cart saved successfully", saved);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{cartId}")
    public ResponseEntity<ApiResponseDto> getCart(@PathVariable String cartId) {
        ShoppingCartDto cart = cartService.getCart(cartId);
        ApiResponseDto response = new ApiResponseDto(true, "Cart retrieved", cart);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{cartId}")
    public ResponseEntity<ApiResponseDto> updateCart(@PathVariable String cartId,
                                                     @Valid @RequestBody ShoppingCartDto cartDto) {
        cartService.updateCart(cartId, cartDto);
        ApiResponseDto response = new ApiResponseDto(true, "Cart updated", null);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<ApiResponseDto> deleteCart(@PathVariable String cartId) {
        cartService.deleteCart(cartId);
        ApiResponseDto response = new ApiResponseDto(true, "Cart deleted", null);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{cartId}/items")
    public ResponseEntity<ApiResponseDto> clearCartItems(@PathVariable String cartId) {
        cartService.clearCartItems(cartId);
        ApiResponseDto response = new ApiResponseDto(true, "Cart emptied", null);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{cartId}/items")
    public ResponseEntity<ApiResponseDto> addItemToCart(@PathVariable String cartId,
                                                        @Valid @RequestBody CartItemDto cartItemDto) {
        CartItemDto added = cartService.addItemToCart(cartId, cartItemDto);
        ApiResponseDto response = new ApiResponseDto(true, "Item added to cart", added);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<ApiResponseDto> updateCartItem(@PathVariable String cartId,
                                                         @PathVariable String itemId,
                                                         @Valid @RequestBody CartItemDto cartItemDto) {
        CartItemDto updated = cartService.updateCartItem(cartId, itemId, cartItemDto);
        ApiResponseDto response = new ApiResponseDto(true, "Cart item updated", updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<ApiResponseDto> removeCartItem(@PathVariable String cartId,
                                                         @PathVariable String itemId) {
        cartService.removeItemFromCart(cartId, itemId);
        ApiResponseDto response = new ApiResponseDto(true, "Item removed from cart", null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{cartId}/items")
    public ResponseEntity<ApiResponseDto> getCartItems(@PathVariable String cartId) {
        List<CartItemDto> items = cartService.getCartItems(cartId);
        ApiResponseDto response = new ApiResponseDto(true, "Cart items retrieved", items);
        return ResponseEntity.ok(response);
    }
}
