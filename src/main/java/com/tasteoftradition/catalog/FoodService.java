package com.tasteoftradition.catalog;

import java.util.List;

public interface FoodService {
    List<Food> getAllFood();
    Food getFoodById(Long id);
    Food createFood(FoodRequest foodRequest, String username);
    Food updateFood(Long id, FoodRequest foodRequest, String username);
    void deleteFood(Long id, String username);
    List<Food> getSellerFoods(String username);
}
