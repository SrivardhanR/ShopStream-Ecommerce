package com.ecommerce.ecommerce_platform.service;

import com.ecommerce.ecommerce_platform.exception.OrderException;
import com.ecommerce.ecommerce_platform.model.Address;
import com.ecommerce.ecommerce_platform.model.Order;
import com.ecommerce.ecommerce_platform.model.User;
import com.ecommerce.ecommerce_platform.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImplementation implements OrderService{

    private CartRepository cartRepository;
    private CartService cartService;
    private ProductService productService;

    public OrderServiceImplementation(CartRepository cartRepository , CartService cartService ,ProductService productService){
        this.cartRepository=cartRepository;
        this.cartService=cartService;
        this.productService = productService;
    }
    @Override
    public Order createOrder(User user, Address shippingAddress) {

        return null;
    }

    @Override
    public Order createOrderById(Long orderId) throws OrderException {
        return null;
    }

    @Override
    public List<Order> usersOrderHistory(Long userId) {
        return List.of();
    }

    @Override
    public Order placedOrder(Long userId) throws OrderException {
        return null;
    }

    @Override
    public Order confirmedOrder(Long userId) throws OrderException {
        return null;
    }

    @Override
    public Order shippedOrder(Long userId) throws OrderException {
        return null;
    }

    @Override
    public Order deliveredOrder(Long userId) throws OrderException {
        return null;
    }

    @Override
    public Order cancelOrder(Long userId) throws OrderException {
        return null;
    }

    @Override
    public List<Order> getAllOrders() {
        return List.of();
    }

    @Override
    public void deleteOrder(Long userId) throws OrderException {

    }
}
