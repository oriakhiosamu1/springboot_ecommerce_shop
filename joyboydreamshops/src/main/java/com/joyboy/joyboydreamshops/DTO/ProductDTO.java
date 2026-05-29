package com.joyboy.joyboydreamshops.DTO;

import java.math.BigDecimal;
import java.util.List;

import com.joyboy.joyboydreamshops.model.Category;

import lombok.Data;


@Data
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private int inventory;
    private String brand;
    private Category category;
    private List<ImageDTO> images;
}
