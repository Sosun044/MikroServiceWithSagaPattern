package com.order.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductRequestDto {

    private String name;
    private String brand;
    private BigDecimal price;
    private String description;
    private Integer quantity;
}
