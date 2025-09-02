package com.ecommerce.ecommerce_platform.service;

import com.ecommerce.ecommerce_platform.exception.ProductException;
import com.ecommerce.ecommerce_platform.model.Cart;
import com.ecommerce.ecommerce_platform.model.User;
import com.ecommerce.ecommerce_platform.request.AddItemRequest;

public interface CartService {
    public Cart createCart(User user);
    public String addCartItem(Long userId , AddItemRequest req) throws ProductException;
    public Cart findUserCart(Long userId);
}
