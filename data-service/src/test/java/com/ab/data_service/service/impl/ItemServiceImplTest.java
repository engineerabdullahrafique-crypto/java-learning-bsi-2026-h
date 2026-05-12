package com.ab.data_service.service.impl;

import com.ab.data_service.dto.ItemDto;
import com.ab.data_service.entity.Item;
import com.ab.data_service.exceptions.ResourceNotFoundException;
import com.ab.data_service.mapper.ItemMapper;
import com.ab.data_service.repository.ItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ItemDataServiceImplTest {

    @Mock
    private ItemRepository itemRepository;

    @Mock
    private ItemMapper itemMapper;

    @InjectMocks
    private ItemServiceImpl itemDataService;

    @Test
    void getAllItems_shouldReturnList() {
        Item entity = new Item("1", 100L, "Red", 10.0, 1.0);
        ItemDto dto = new ItemDto("1", 100L, "Red", 10.0, 1.0);

        when(itemRepository.findAll()).thenReturn(List.of(entity));
        when(itemMapper.toDtoList(anyList())).thenReturn(List.of(dto));

        List<ItemDto> result = itemDataService.getAllItems();

        assertEquals(1, result.size());
    }

    @Test
    void getItemById_shouldReturnDto() {
        Item entity = new Item("1", 100L, "Red", 10.0, 1.0);
        ItemDto dto = new ItemDto("1", 100L, "Red", 10.0, 1.0);

        when(itemRepository.findById("1")).thenReturn(Optional.of(entity));
        when(itemMapper.toDto(entity)).thenReturn(dto);

        ItemDto result = itemDataService.getItemById("1");

        assertNotNull(result);
    }

    @Test
    void getItemById_notFound_shouldThrow() {
        when(itemRepository.findById("1")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> itemDataService.getItemById("1"));
    }

    @Test
    void getItemByUpc_shouldReturnDto() {
        Item entity = new Item("1", 100L, "Red", 10.0, 1.0);
        ItemDto dto = new ItemDto("1", 100L, "Red", 10.0, 1.0);

        when(itemRepository.findByUpc(100L)).thenReturn(Optional.of(entity));
        when(itemMapper.toDto(entity)).thenReturn(dto);

        ItemDto result = itemDataService.getItemByUpc(100L);

        assertNotNull(result);
    }

    @Test
    void getItemByUpc_notFound_shouldThrow() {
        when(itemRepository.findByUpc(100L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> itemDataService.getItemByUpc(100L));
    }
}