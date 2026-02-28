package com.tasteoftradition.catalog;

import com.tasteoftradition.entity.Seller;
import com.tasteoftradition.entity.User;
import com.tasteoftradition.repository.SellerRepository;
import com.tasteoftradition.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    FoodRepository foodRepository;

    @Autowired
    SellerRepository sellerRepository;

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    UserRepository userRepository;

    @Override
    public List<Food> getAllFood() {
        return foodRepository.findByIsAvailableTrue();
    }

    @Override
    public Food getFoodById(Long id) {
        return foodRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new RuntimeException("Error: Food not found."));
    }

    @Override
    public Food createFood(FoodRequest foodRequest, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Error: User not found."));

        Seller seller = sellerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Error: Seller not found for this user."));

        Category category = categoryRepository.findById(Objects.requireNonNull(foodRequest.getCategoryId()))
                .orElseThrow(() -> new RuntimeException("Error: Category not found."));

        Food food = new Food();
        food.setName(foodRequest.getName());
        food.setDescription(foodRequest.getDescription());
        food.setPrice(foodRequest.getPrice());
        food.setQuantity(foodRequest.getQuantity());
        food.setAvailable(foodRequest.isAvailable());
        food.setImageUrl(foodRequest.getImageUrl());
        food.setFoodType(foodRequest.getFoodType());
        food.setSeller(seller);
        food.setCategory(category);

        return foodRepository.save(food);
    }

    @Override
    public Food updateFood(Long id, FoodRequest foodRequest, String username) {
        Food food = getFoodById(id);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Error: User not found."));

        if (!food.getSeller().getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Error: You can only update your own food items.");
        }

        Category category = categoryRepository.findById(Objects.requireNonNull(foodRequest.getCategoryId()))
                .orElseThrow(() -> new RuntimeException("Error: Category not found."));

        food.setName(foodRequest.getName());
        food.setDescription(foodRequest.getDescription());
        food.setPrice(foodRequest.getPrice());
        food.setQuantity(foodRequest.getQuantity());
        food.setAvailable(foodRequest.isAvailable());
        food.setImageUrl(foodRequest.getImageUrl());
        food.setFoodType(foodRequest.getFoodType());
        food.setCategory(category);

        return foodRepository.save(food);
    }

    @Override
    public void deleteFood(Long id, String username) {
        Food food = getFoodById(id);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Error: User not found."));

        if (!food.getSeller().getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Error: You can only delete your own food items.");
        }

        foodRepository.delete(food);
    }

    @Override
    public List<Food> getSellerFoods(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Error: User not found."));

        Seller seller = sellerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Error: Seller not found."));

        return foodRepository.findBySellerId(seller.getId());
    }
}
