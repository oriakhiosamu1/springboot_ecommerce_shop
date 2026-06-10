package com.joyboy.joyboydreamshops.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.joyboy.joyboydreamshops.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

    void deleteAllById(Long id);
    // Cart getCartByUserId(Long userId);
    Cart findByUserId(Long userId);
    
    @Query("SELECT c FROM Cart c WHERE c.user.userId = :userId")
    Optional<Cart> getCartByUserId(@Param("userId") Long userId);

}
