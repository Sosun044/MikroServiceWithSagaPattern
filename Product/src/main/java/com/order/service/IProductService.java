package com.order.service;

import com.order.dto.ProductRequestDto;
import com.order.dto.ProductResponseDto;
import org.apache.coyote.Response;

import java.util.List;

public interface IProductService {

    ProductResponseDto insertProduct(ProductRequestDto productRequestDto);
    ProductResponseDto findById(String id);
    List<ProductResponseDto> findByName(String name);
    public List<ProductResponseDto> findByNameWithTemplate(String name);
    List<ProductResponseDto> findAll();
    ProductResponseDto updateProduct(String id,ProductRequestDto productRequestDto);
    void deleteById(String id);

}
