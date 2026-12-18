package com.demo.mydemo.domain.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class ProductsDto {
    private Long id;
    private String name;
    private BigDecimal price;
}
