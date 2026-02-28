package com.tasteoftradition.cart;

public interface CartService {
    Cart addToCart(CartRequest cartRequest, String username);
    Cart getCart(String username);
    void removeFromCart(Long itemId, String username);
}
