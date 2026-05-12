package com.ab.cart_service.client;

import com.ab.cart_service.dto.ApiResponseDto;
import com.ab.cart_service.dto.CartItemDto;
import com.ab.cart_service.dto.CartResponseDto;
import com.ab.cart_service.dto.ItemResponseDto;
import com.ab.cart_service.exceptions.BadRequestException;
import com.ab.cart_service.exceptions.CartNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DataStoreClientTest {

    @Mock
    private RestTemplate restTemplate;

    private DataStoreClient dataStoreClient;

    private static final String BASE_URL = "http://localhost:8081";

    @BeforeEach
    void setUp() {
        dataStoreClient = new DataStoreClient(restTemplate, BASE_URL);
    }

    @Test
    void saveCart_shouldReturnCartResponseDto() {
        CartResponseDto requestDto = new CartResponseDto("cart-1", 0, 0.0, 0.0, List.of());
        CartResponseDto expectedResponse = new CartResponseDto("cart-1", 0, 0.0, 0.0, List.of());

        ApiResponseDto apiResponse = new ApiResponseDto(true, "ok", expectedResponse);
        ResponseEntity<ApiResponseDto> responseEntity = new ResponseEntity<>(apiResponse, HttpStatus.CREATED);

        when(restTemplate.postForEntity(
                eq(BASE_URL + "/api/data/carts"),
                any(HttpEntity.class),
                eq(ApiResponseDto.class))
        ).thenReturn(responseEntity);

        CartResponseDto result = dataStoreClient.saveCart(requestDto);

        assertNotNull(result);
        assertEquals("cart-1", result.getCartId());
        verify(restTemplate).postForEntity(eq(BASE_URL + "/api/data/carts"), any(HttpEntity.class), eq(ApiResponseDto.class));
    }

    @Test
    void saveCart_shouldThrowBadRequestException_on400() {
        when(restTemplate.postForEntity(anyString(), any(HttpEntity.class), eq(ApiResponseDto.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST, "bad request"));

        assertThrows(BadRequestException.class, () ->
                dataStoreClient.saveCart(new CartResponseDto()));
    }

    @Test
    void saveCart_shouldThrowCartNotFoundException_on404() {
        when(restTemplate.postForEntity(anyString(), any(HttpEntity.class), eq(ApiResponseDto.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND, "not found"));

        assertThrows(CartNotFoundException.class, () ->
                dataStoreClient.saveCart(new CartResponseDto()));
    }

    @Test
    void getCart_shouldReturnCart() {
        CartResponseDto cart = new CartResponseDto("cart-1", 2, 39.98, 0.0, List.of());
        ApiResponseDto apiResponse = new ApiResponseDto(true, "ok", cart);
        when(restTemplate.getForEntity(eq(BASE_URL + "/api/data/carts/cart-1"), eq(ApiResponseDto.class)))
                .thenReturn(new ResponseEntity<>(apiResponse, HttpStatus.OK));

        CartResponseDto result = dataStoreClient.getCart("cart-1");
        assertNotNull(result);
        assertEquals("cart-1", result.getCartId());
    }

    @Test
    void getCart_shouldThrowCartNotFoundException_on404() {
        when(restTemplate.getForEntity(anyString(), eq(ApiResponseDto.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND, "not found"));
        assertThrows(CartNotFoundException.class, () -> dataStoreClient.getCart("cart-1"));
    }

    @Test
    void updateCart_shouldCallExchange() {

        CartResponseDto dto = new CartResponseDto("cart-1", 1, 10.0, 0.0, null);
        dataStoreClient.updateCart("cart-1", dto);

        verify(restTemplate).exchange(
                eq(BASE_URL + "/api/data/carts/cart-1"),
                eq(HttpMethod.PUT),
                any(HttpEntity.class),
                eq(ApiResponseDto.class));
    }

    @Test
    void updateCart_shouldThrowBadRequest_on400() {
        when(restTemplate.exchange(anyString(), eq(HttpMethod.PUT), any(HttpEntity.class), eq(ApiResponseDto.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST, "bad"));
        assertThrows(BadRequestException.class, () ->
                dataStoreClient.updateCart("cart-1", new CartResponseDto()));
    }

    @Test
    void deleteCart_shouldCallDelete() {
        dataStoreClient.deleteCart("cart-1");
        verify(restTemplate).delete(BASE_URL + "/api/data/carts/cart-1");
    }

    @Test
    void deleteCart_shouldThrowCartNotFoundException_on404() {
        doThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND, "not found"))
                .when(restTemplate).delete(anyString());
        assertThrows(CartNotFoundException.class, () -> dataStoreClient.deleteCart("cart-1"));
    }

    @Test
    void clearCartItems_shouldCallDelete() {
        dataStoreClient.clearCartItems("cart-1");
        verify(restTemplate).delete(BASE_URL + "/api/data/carts/cart-1/items");
    }

    @Test
    void addItemToCart_shouldReturnCartItemDto() {
        CartItemDto requestDto = new CartItemDto("item-1", 3, 100L, "Red", 10.0, 0.0);
        CartItemDto responseDto = new CartItemDto("item-1", 3, 100L, "Red", 10.0, 0.0);
        ApiResponseDto apiResp = new ApiResponseDto(true, "ok", responseDto);
        when(restTemplate.postForEntity(
                eq(BASE_URL + "/api/data/carts/cart-1/items"),
                any(HttpEntity.class),
                eq(ApiResponseDto.class))
        ).thenReturn(new ResponseEntity<>(apiResp, HttpStatus.CREATED));

        CartItemDto result = dataStoreClient.addItemToCart("cart-1", requestDto);
        assertNotNull(result);
        assertEquals(3, result.getQuantity());
    }

    @Test
    void addItemToCart_shouldThrowBadRequest_on400() {
        when(restTemplate.postForEntity(anyString(), any(HttpEntity.class), eq(ApiResponseDto.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST));
        assertThrows(BadRequestException.class, () ->
                dataStoreClient.addItemToCart("cart-1", new CartItemDto()));
    }


    @Test
    void updateCartItem_shouldReturnUpdatedItem() {
        CartItemDto requestDto = new CartItemDto("item-1", 5, 0L, null, 0, 0);
        CartItemDto responseDto = new CartItemDto("item-1", 5, 100L, "Red", 10.0, 0.0);
        ApiResponseDto apiResp = new ApiResponseDto(true, "ok", responseDto);
        when(restTemplate.exchange(
                eq(BASE_URL + "/api/data/carts/cart-1/items/item-1"),
                eq(HttpMethod.PUT),
                any(HttpEntity.class),
                eq(ApiResponseDto.class))
        ).thenReturn(new ResponseEntity<>(apiResp, HttpStatus.OK));

        CartItemDto result = dataStoreClient.updateCartItem("cart-1", "item-1", requestDto);
        assertEquals(5, result.getQuantity());
    }

    @Test
    void removeItemFromCart_shouldCallDelete() {
        dataStoreClient.removeItemFromCart("cart-1", "item-1");
        verify(restTemplate).delete(BASE_URL + "/api/data/carts/cart-1/items/item-1");
    }

    @Test
    void getCartItems_shouldReturnList() {
        CartItemDto item = new CartItemDto("item-1", 2, 100L, "Red", 10.0, 0.0);
        ApiResponseDto apiResp = new ApiResponseDto(true, "ok", List.of(item));
        when(restTemplate.getForEntity(eq(BASE_URL + "/api/data/carts/cart-1/items"), eq(ApiResponseDto.class)))
                .thenReturn(new ResponseEntity<>(apiResp, HttpStatus.OK));

        List<CartItemDto> items = dataStoreClient.getCartItems("cart-1");
        assertEquals(1, items.size());
        assertEquals("item-1", items.get(0).getItemId());
    }

    @Test
    void getItemById_shouldReturnItem() {
        ItemResponseDto item = new ItemResponseDto("item-1", 100L, "Red", 10.0, 0.0);
        ApiResponseDto apiResp = new ApiResponseDto(true, "ok", item);
        when(restTemplate.getForEntity(eq(BASE_URL + "/api/data/items/item-1"), eq(ApiResponseDto.class)))
                .thenReturn(new ResponseEntity<>(apiResp, HttpStatus.OK));

        ItemResponseDto result = dataStoreClient.getItemById("item-1");
        assertNotNull(result);
        assertEquals(100L, result.getUpc());
    }

    @Test
    void getItemById_shouldThrowCartNotFoundException_on404() {
        when(restTemplate.getForEntity(anyString(), eq(ApiResponseDto.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND));
        assertThrows(CartNotFoundException.class, () -> dataStoreClient.getItemById("item-1"));
    }

    @Test
    void getAllItems_shouldReturnList() {
        ItemResponseDto item = new ItemResponseDto("item-1", 100L, "Red", 10.0, 0.0);
        ApiResponseDto apiResp = new ApiResponseDto(true, "ok", List.of(item));
        when(restTemplate.getForEntity(eq(BASE_URL + "/api/data/items"), eq(ApiResponseDto.class)))
                .thenReturn(new ResponseEntity<>(apiResp, HttpStatus.OK));

        List<ItemResponseDto> items = dataStoreClient.getAllItems();
        assertEquals(1, items.size());
    }

    @Test
    void anyMethod_shouldThrowRuntimeException_on500() {
        when(restTemplate.getForEntity(anyString(), eq(ApiResponseDto.class)))
                .thenThrow(new HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR));
        assertThrows(RuntimeException.class, () -> dataStoreClient.getCart("any"));
    }
}