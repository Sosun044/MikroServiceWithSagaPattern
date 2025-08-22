package com.order.controller;

import com.order.dto.ProductRequestDto;
import com.order.dto.ProductResponseDto;
import com.order.model.Product;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


public interface IProductController {

    ProductResponseDto insertProduct(ProductRequestDto productRequestDto);
    ProductResponseDto findById(String id);
    List<ProductResponseDto> findByName(String name);
    List<ProductResponseDto> findByNameWithTemplate(String name);
    List<ProductResponseDto> findAll();
    ProductResponseDto updateProduct(String id,ProductRequestDto productRequestDto);
    void deleteById(String id);
}
