package com.ab.cart_service.cotroller;

import com.ab.cart_service.dto.*;
import com.ab.cart_service.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping
    public ResponseEntity<ApiResponseDto> createCart() {
        CartResponseDto cart = cartService.createCart();
        ApiResponseDto response = new ApiResponseDto(true, "Cart created", cart);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{cartId}")
    public ResponseEntity<ApiResponseDto> getCart(@PathVariable String cartId) {
        CartResponseDto cart = cartService.getCart(cartId);
        ApiResponseDto response = new ApiResponseDto(true, "Cart retrieved", cart);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{cartId}/items")
    public ResponseEntity<ApiResponseDto> getCartItems(@PathVariable String cartId) {
        List<CartItemDto> items = cartService.getCartItems(cartId);
        ApiResponseDto response = new ApiResponseDto(true, "Cart items retrieved", items);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{cartId}/items")
    public ResponseEntity<ApiResponseDto> addItemToCart(@PathVariable String cartId,
                                                        @Valid @RequestBody AddItemRequestDto request) {
        CartResponseDto updatedCart = cartService.addItemToCart(cartId, request);
        ApiResponseDto response = new ApiResponseDto(true, "Item added to cart", updatedCart);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<ApiResponseDto> updateItemQuantity(@PathVariable String cartId,
                                                             @PathVariable String itemId,
                                                             @Valid @RequestBody UpdateItemRequestDto request) {
        CartResponseDto updatedCart = cartService.updateItemQuantity(cartId, itemId, request);
        ApiResponseDto response = new ApiResponseDto(true, "Item quantity updated", updatedCart);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<ApiResponseDto> removeItem(@PathVariable String cartId,
                                                     @PathVariable String itemId) {
        CartResponseDto updatedCart = cartService.removeItem(cartId, itemId);
        ApiResponseDto response = new ApiResponseDto(true, "Item removed", updatedCart);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{cartId}/items")
    public ResponseEntity<ApiResponseDto> emptyCart(@PathVariable String cartId) {
        CartResponseDto updatedCart = cartService.emptyCart(cartId);
        ApiResponseDto response = new ApiResponseDto(true, "Cart emptied", updatedCart);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<ApiResponseDto> deleteCart(@PathVariable String cartId) {
        cartService.deleteCart(cartId);
        ApiResponseDto response = new ApiResponseDto(true, "Cart deleted", null);
        return ResponseEntity.ok(response);
    }
}