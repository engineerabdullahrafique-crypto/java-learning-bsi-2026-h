package com.ab.data_service.mapper;

import com.ab.data_service.dto.ItemDto;
import com.ab.data_service.entity.Item;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemMapper {
    ItemDto toDto(Item entity);

    Item toEntity(ItemDto dto);

    List<ItemDto> toDtoList(List<Item> entities);
}
