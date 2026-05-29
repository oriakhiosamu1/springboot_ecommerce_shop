package com.joyboy.joyboydreamshops.service;

import java.math.BigDecimal;

import com.joyboy.joyboydreamshops.model.Cart;

public interface ICartService {
    Cart getCart(Long id);
    void clearCart(Long id);
    BigDecimal getTotalPrice(Long id);
    Long initialiseNewCart();
    Cart getCartByUserId(Long userId);
}
