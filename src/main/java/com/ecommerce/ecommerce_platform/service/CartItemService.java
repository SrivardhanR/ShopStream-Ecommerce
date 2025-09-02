package com.ecommerce.ecommerce_platform.service;

import com.ecommerce.ecommerce_platform.exception.CartItemException;
import com.ecommerce.ecommerce_platform.exception.UserException;
import com.ecommerce.ecommerce_platform.model.Cart;
import com.ecommerce.ecommerce_platform.model.CartItem;
import com.ecommerce.ecommerce_platform.model.Product;

public interface CartItemService {
    public CartItem createCartItem(CartItem cartItem);

    public CartItem updateCartItem(Long userId, Long id , CartItem cartItem) throws CartItemException, UserException;

    public CartItem isCartItemExist(Cart cart, Product product , String size , Long userId);

    public void removeCartItem(Long userId, Long cartItemId) throws CartItemException , UserException;

    public CartItem findCartItemById(Long cartItemId) throws CartItemException;


}

