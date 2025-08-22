package com.order.controller.impl;

import com.order.controller.IProductController;
import com.order.dto.ProductRequestDto;
import com.order.dto.ProductResponseDto;
import com.order.service.IProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("rest/api/product")
public class ProductControllerImpl implements IProductController {

    private final IProductService productService;

    public ProductControllerImpl(IProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/insert")
    @Override
    public ProductResponseDto insertProduct(@RequestBody ProductRequestDto productRequestDto) {
        return productService.insertProduct(productRequestDto);
    }
    @GetMapping("find-by-id/{id}")
    @Override
    public ProductResponseDto findById(@PathVariable String id) {
        return productService.findById(id);
    }

    @GetMapping("find-by-name/{name}")
    @Override
    public List<ProductResponseDto> findByName(@PathVariable String name) {
        return productService.findByName(name);
    }

    @GetMapping("find-by-name-with-template/{name}")
    @Override
    public List<ProductResponseDto> findByNameWithTemplate(@PathVariable String name) {
        return productService.findByNameWithTemplate(name);
    }

    @GetMapping("find-all")
    @Override
    public List<ProductResponseDto> findAll() {
        return productService.findAll();
    }
    @PutMapping("update/{id}")
    @Override
    public ProductResponseDto updateProduct(@PathVariable String id,@RequestBody ProductRequestDto productRequestDto) {
        return productService.updateProduct(id, productRequestDto);
    }

    @DeleteMapping("delete/{id}")
    @Override
    public void deleteById(@PathVariable String id) {
        productService.deleteById(id);
    }
}
