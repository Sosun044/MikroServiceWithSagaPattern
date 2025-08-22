package com.order.mapper;

import com.order.dto.ItemDto;
import com.order.dto.ItemRequestDto;
import com.order.model.Item;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    public Item toEntity(ItemRequestDto itemRequestDto);

    public  ItemDto toDto(Item item);
}
