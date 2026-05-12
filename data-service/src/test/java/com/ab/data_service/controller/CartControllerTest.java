package com.ab.data_service.controller;

import com.ab.data_service.dto.CartItemDto;
import com.ab.data_service.dto.ShoppingCartDto;
import com.ab.data_service.service.CartService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CartController.class)
class CartDataControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CartService cartDataService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void saveCart_shouldReturnCreated() throws Exception {
        ShoppingCartDto cartDto = new ShoppingCartDto("cart-1", 0, 0.0, 0.0, List.of());

        when(cartDataService.saveCart(any())).thenReturn(cartDto);

        mockMvc.perform(post("/api/data/carts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cartDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.cartId").value("cart-1"));
    }

    @Test
    void getCart_shouldReturnCart() throws Exception {
        ShoppingCartDto cartDto = new ShoppingCartDto("cart-1", 2, 50.0, 5.0,
                List.of(new CartItemDto("item-1", 2, 100L, "Red", 25.0, 2.5)));

        when(cartDataService.getCart("cart-1")).thenReturn(cartDto);

        mockMvc.perform(get("/api/data/carts/cart-1"))
                // Step 4: assertion
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.cartId").value("cart-1"))
                .andExpect(jsonPath("$.data.items[0].itemId").value("item-1"));
    }

    @Test
    void updateCart_shouldReturnOk() throws Exception {

        ShoppingCartDto cartDto = new ShoppingCartDto("cart-1", 0, 0.0, 0.0, null);

        mockMvc.perform(put("/api/data/carts/cart-1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cartDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        verify(cartDataService).updateCart(eq("cart-1"), any());
    }

    @Test
    void deleteCart_shouldReturnOk() throws Exception {

        mockMvc.perform(delete("/api/data/carts/cart-1"))
                .andExpect(status().isOk());

        verify(cartDataService).deleteCart("cart-1");
    }

    @Test
    void clearCartItems_shouldReturnOk() throws Exception {
        mockMvc.perform(delete("/api/data/carts/cart-1/items"))
                .andExpect(status().isOk());

        verify(cartDataService).clearCartItems("cart-1");
    }

    @Test
    void addItemToCart_shouldReturnCreated() throws Exception {
        CartItemDto dto = new CartItemDto("item-1", 3, 100L, "Red", 25.0, 2.5);

        when(cartDataService.addItemToCart(anyString(), any())).thenReturn(dto);

        mockMvc.perform(post("/api/data/carts/cart-1/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.quantity").value(3));
    }

    @Test
    void updateCartItem_shouldReturnOk() throws Exception {
        CartItemDto dto = new CartItemDto("item-1", 5, 100L, "Red", 25.0, 2.5);

        when(cartDataService.updateCartItem(anyString(), anyString(), any())).thenReturn(dto);

        mockMvc.perform(put("/api/data/carts/cart-1/items/item-1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.quantity").value(5));
    }

    @Test
    void removeCartItem_shouldReturnOk() throws Exception {
        mockMvc.perform(delete("/api/data/carts/cart-1/items/item-1"))
                .andExpect(status().isOk());

        verify(cartDataService).removeItemFromCart("cart-1", "item-1");
    }

    @Test
    void getCartItems_shouldReturnList() throws Exception {
        CartItemDto dto = new CartItemDto("item-1", 2, 100L, "Red", 25.0, 2.5);

        when(cartDataService.getCartItems("cart-1")).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/data/carts/cart-1/items"))
                // Step 4: assertion
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].itemId").value("item-1"));
    }
}