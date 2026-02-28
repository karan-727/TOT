package com.tasteoftradition.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodRepository extends JpaRepository<Food, Long> {
    List<Food> findByIsAvailableTrue();
    List<Food> findBySellerId(Long sellerId);
    List<Food> findByCategoryId(Long categoryId);
}
