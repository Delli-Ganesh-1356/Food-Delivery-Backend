package com.food.foodsApi.Service;


import com.food.foodsApi.Io.CartRequest;
import com.food.foodsApi.Io.CartResponse;

public interface CartService {
    CartResponse addToCart(CartRequest request);

    CartResponse getCart();

    CartResponse removeFromCart(CartRequest cartRequest);

    void clearCart();
}
