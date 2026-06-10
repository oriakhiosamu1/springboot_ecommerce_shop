package com.joyboy.joyboydreamshops.service;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.joyboy.joyboydreamshops.Repository.CartItemRepository;
import com.joyboy.joyboydreamshops.Repository.CartRepository;
import com.joyboy.joyboydreamshops.model.Cart;
import com.joyboy.joyboydreamshops.model.CartItem;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService implements ICartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final AtomicLong cartIdGenerator = new AtomicLong(0);

    @Override
    public Cart getCart(Long id) {
        Cart cart = cartRepository.findById(id).orElseThrow(() -> new RuntimeException("Cart not found"));
        BigDecimal totalAmount = cart.getTotalAmount();
        cart.setTotalAmount(totalAmount);

        return cartRepository.save(cart);
    }

    @Override
    public void clearCart(Long id) {
        Cart cart = getCart(id);
        cartItemRepository.deleteAllByCartId(id);
        cart.getCartItems().clear();
        cartRepository.deleteAllById(id);
    }

    @Override
    public BigDecimal getTotalPrice(Long id) {
        Cart cart = getCart(id);
        // return cart.getCartItems().stream().map(CartItem :: getTotalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        return cart.getTotalAmount();
    }

    @Override
    public Long initialiseNewCart(){
        Cart newCart = new Cart();
        Long newCartId = cartIdGenerator.incrementAndGet();
        newCart.setId(newCartId);
        return cartRepository.save(newCart).getId();
    }

    @Override
    public Cart getCartByUserId(Long userId) {
        Cart cart = cartRepository.getCartByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
        // if (cart == null) {
        //     cart = new Cart();
        //     // cart.setUserId(userId);
        //     cart.setUser(new com.joyboy.joyboydreamshops.model.User(userId));
        //     cartRepository.save(cart);
        // }
        return cart;
    }

    // @Override
    // public Cart getCartByUserId(Long userId){
    //     return cartRepository.findByUserId(userId);
    // }

}
