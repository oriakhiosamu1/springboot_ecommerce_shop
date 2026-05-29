package com.joyboy.joyboydreamshops.service;

import java.util.List;

import com.joyboy.joyboydreamshops.model.Order;

public interface IOrderService {
    Order placeOrder(Long userId);
    Order getOrderById(Long orderId);
    List<Order> getUserOrders(Long userId);
}
