package com.joyboy.joyboydreamshops.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.joyboy.joyboydreamshops.model.CartItem;
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    void deleteAllByCartId(Long id);

}
