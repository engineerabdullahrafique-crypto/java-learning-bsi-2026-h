package com.ab.data_service.controller;

import static org.junit.jupiter.api.Assertions.*;

import com.ab.data_service.dto.ItemDto;
import com.ab.data_service.service.ItemService;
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
class ItemDataControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ItemService itemDataService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllItems_shouldReturnList() throws Exception {
        ItemDto dto = new ItemDto("1", 100L, "Red", 10.0, 1.0);
        when(itemDataService.getAllItems()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/data/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].itemId").value("1"));
    }

    @Test
    void getItemById_shouldReturnItem() throws Exception {
        ItemDto dto = new ItemDto("1", 100L, "Red", 10.0, 1.0);
        when(itemDataService.getItemById("1")).thenReturn(dto);

        mockMvc.perform(get("/api/data/items/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.upc").value(100L));
    }

    @Test
    void getItemByUpc_shouldReturnItem() throws Exception {
        ItemDto dto = new ItemDto("1", 100L, "Red", 10.0, 1.0);
        when(itemDataService.getItemByUpc(100L)).thenReturn(dto);

        mockMvc.perform(get("/api/data/items/upc/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.color").value("Red"));
    }
}