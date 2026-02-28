package com.tasteoftradition.cart;

import com.tasteoftradition.catalog.Food;
import com.tasteoftradition.catalog.FoodRepository;
import com.tasteoftradition.entity.User;
import com.tasteoftradition.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Objects;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public Cart addToCart(CartRequest cartRequest, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });

        Food food = foodRepository.findById(Objects.requireNonNull(cartRequest.getFoodId(), "Food ID cannot be null"))
                .orElseThrow(() -> new RuntimeException("Food not found"));

        Optional<CartItem> existingItem = cart.getCartItems().stream()
                .filter(item -> item.getFood().getId().equals(food.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + cartRequest.getQuantity());
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setFood(food);
            newItem.setQuantity(cartRequest.getQuantity());
            cart.getCartItems().add(newItem);
        }

        updateTotalAmount(cart);
        return cartRepository.save(cart);
    }

    @Override
    public Cart getCart(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }

    @Override
    @Transactional
    public void removeFromCart(Long itemId, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.getCartItems().removeIf(item -> item.getId().equals(itemId));
        updateTotalAmount(cart);
        cartRepository.save(cart);
    }

    private void updateTotalAmount(Cart cart) {
        double total = cart.getCartItems().stream()
                .mapToDouble(item -> item.getFood().getPrice() * item.getQuantity())
                .sum();
        cart.setTotalAmount(total);
    }
}
