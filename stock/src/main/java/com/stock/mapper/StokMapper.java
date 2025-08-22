package com.stock.mapper;

import com.stock.dto.StokDto;
import com.stock.model.Stok;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StokMapper {

    public Stok toEntity(StokDto stokDto);

    public StokDto toDto(Stok stok);
}
