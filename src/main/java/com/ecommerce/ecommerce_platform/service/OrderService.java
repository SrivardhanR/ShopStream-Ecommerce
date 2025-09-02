package com.ecommerce.ecommerce_platform.service;

import com.ecommerce.ecommerce_platform.exception.OrderException;
import com.ecommerce.ecommerce_platform.model.Address;
import com.ecommerce.ecommerce_platform.model.Order;
import com.ecommerce.ecommerce_platform.model.User;

import java.util.List;

public interface OrderService {
    public Order createOrder(User user, Address shippingAddress);
    public Order createOrderById(Long orderId) throws OrderException;
    public List<Order> usersOrderHistory(Long userId);
    public Order placedOrder(Long userId) throws OrderException;
    public Order confirmedOrder(Long userId) throws OrderException;
    public Order shippedOrder(Long userId) throws OrderException;
    public Order deliveredOrder(Long userId) throws OrderException;
    public Order cancelOrder(Long userId) throws OrderException;
    public List<Order> getAllOrders();
    public void deleteOrder(Long userId) throws OrderException;

}
