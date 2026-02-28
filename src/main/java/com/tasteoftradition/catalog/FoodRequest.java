package com.tasteoftradition.catalog;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FoodRequest {
    private String name;
    private String description;
    private Double price;
    private Integer quantity;
    private boolean available;
    private String imageUrl;
    private Long categoryId;
    private Food.FoodType foodType;
}
