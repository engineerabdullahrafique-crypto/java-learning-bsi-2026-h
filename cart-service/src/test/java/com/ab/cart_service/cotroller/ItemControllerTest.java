package com.ab.cart_service.cotroller;

import com.ab.cart_service.client.DataStoreClient;
import com.ab.cart_service.dto.ItemResponseDto;
import com.ab.cart_service.exceptions.CartNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ItemController.class)
class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DataStoreClient dataStoreClient;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllItems_shouldReturnList() throws Exception {
        ItemResponseDto item = new ItemResponseDto("item-1", 100001L, "Red", 19.99, 2.0);

        when(dataStoreClient.getAllItems()).thenReturn(List.of(item));

        mockMvc.perform(get("/api/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].itemId").value("item-1"))
                .andExpect(jsonPath("$.data[0].upc").value(100001L))
                .andExpect(jsonPath("$.data[0].color").value("Red"));
    }

    @Test
    void getItemById_shouldReturnItem() throws Exception {
        ItemResponseDto item = new ItemResponseDto("item-1", 100001L, "Red", 19.99, 2.0);

        when(dataStoreClient.getItemById("item-1")).thenReturn(item);

        mockMvc.perform(get("/api/items/item-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.itemId").value("item-1"))
                .andExpect(jsonPath("$.data.price").value(19.99));
    }

    @Test
    void getItemById_notFound_shouldReturn404() throws Exception {
        when(dataStoreClient.getItemById("unknown")).thenThrow(new CartNotFoundException("Item not found"));

        mockMvc.perform(get("/api/items/unknown"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Item not found"));
    }
}