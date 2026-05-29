package com.joyboy.joyboydreamshops.Request;

import java.math.BigDecimal;

import com.joyboy.joyboydreamshops.model.Category;

import lombok.Data;

@Data
public class AddProductRequest {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private int inventory;
    private String brand;
    private Category category;
}
