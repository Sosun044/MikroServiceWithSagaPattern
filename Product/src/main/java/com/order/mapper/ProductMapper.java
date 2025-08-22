package com.order.mapper;


import com.order.dto.ProductRequestDto;
import com.order.dto.ProductResponseDto;
import com.order.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

       public Product  toEntity(ProductRequestDto productRequestDto);

       public ProductResponseDto toDto(Product product);

}
