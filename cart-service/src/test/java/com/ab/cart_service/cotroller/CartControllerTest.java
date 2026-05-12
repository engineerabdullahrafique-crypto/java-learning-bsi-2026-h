package com.ab.cart_service.cotroller;

import com.ab.cart_service.dto.AddItemRequestDto;
import com.ab.cart_service.dto.CartItemDto;
import com.ab.cart_service.dto.CartResponseDto;
import com.ab.cart_service.dto.UpdateItemRequestDto;
import com.ab.cart_service.service.CartService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CartController.class)
class CartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CartService cartService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createCart_shouldReturnCreated() throws Exception {

        CartResponseDto cart = new CartResponseDto("cart-1", 0, 0.0, 0.0, List.of());

        when(cartService.createCart()).thenReturn(cart);


        mockMvc.perform(post("/api/carts"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.cartId").value("cart-1"));
    }

    @Test
    void getCart_shouldReturnCart() throws Exception {

        CartResponseDto cart = new CartResponseDto("cart-1", 2, 50.0, 5.0,
                List.of(new CartItemDto("i1", 2, 100L, "Red", 25.0, 2.5)));


        when(cartService.getCart("cart-1")).thenReturn(cart);


        mockMvc.perform(get("/api/carts/cart-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.items[0].itemId").value("i1"));
    }

    @Test
    void getCartItems_shouldReturnList() throws Exception {

        CartItemDto item = new CartItemDto("i1", 2, 100L, "Red", 25.0, 2.5);

        when(cartService.getCartItems("cart-1")).thenReturn(List.of(item));

        mockMvc.perform(get("/api/carts/cart-1/items"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].itemId").value("i1"));
    }

    @Test
    void addItemToCart_shouldReturnUpdatedCart() throws Exception {

        AddItemRequestDto request = new AddItemRequestDto("item-1", 3);
        CartResponseDto updated = new CartResponseDto("cart-1", 3, 59.97, 6.0,
                List.of(new CartItemDto("item-1", 3, 100L, "Red", 19.99, 2.0)));

        when(cartService.addItemToCart(eq("cart-1"), any())).thenReturn(updated);

        mockMvc.perform(post("/api/carts/cart-1/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.grandTotal").value(59.97));
    }

    @Test
    void addItemToCart_invalidRequest_shouldReturn400() throws Exception {

        AddItemRequestDto invalid = new AddItemRequestDto("", 0);

        mockMvc.perform(post("/api/carts/cart-1/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateItemQuantity_shouldReturnOk() throws Exception {

        UpdateItemRequestDto request = new UpdateItemRequestDto(5);
        CartResponseDto updated = new CartResponseDto("cart-1", 5, 99.95, 10.0,
                List.of(new CartItemDto("item-1", 5, 100L, "Red", 19.99, 2.0)));


        when(cartService.updateItemQuantity(eq("cart-1"), eq("item-1"), any())).thenReturn(updated);

        mockMvc.perform(put("/api/carts/cart-1/items/item-1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.itemCount").value(5));
    }

    @Test
    void removeItem_shouldReturnUpdatedCart() throws Exception {

        CartResponseDto updated = new CartResponseDto("cart-1", 0, 0.0, 0.0, List.of());


        when(cartService.removeItem("cart-1", "item-1")).thenReturn(updated);


        mockMvc.perform(delete("/api/carts/cart-1/items/item-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.itemCount").value(0));
    }

    @Test
    void emptyCart_shouldReturnZeroTotals() throws Exception {

        CartResponseDto emptied = new CartResponseDto("cart-1", 0, 0.0, 0.0, List.of());

        when(cartService.emptyCart("cart-1")).thenReturn(emptied);

        mockMvc.perform(delete("/api/carts/cart-1/items"))
                // Step 4: assertion
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.grandTotal").value(0.0));
    }

    @Test
    void deleteCart_shouldReturnOk() throws Exception {

        mockMvc.perform(delete("/api/carts/cart-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}