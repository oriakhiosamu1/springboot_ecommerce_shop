package com.joyboy.joyboydreamshops.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.joyboy.joyboydreamshops.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

    void deleteAllById(Long id);
    Cart getCartByUserId(Long userId);
    Cart findByUserId(Long userId);

}
