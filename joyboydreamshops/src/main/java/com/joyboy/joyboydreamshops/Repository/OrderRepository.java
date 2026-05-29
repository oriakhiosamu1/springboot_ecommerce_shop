package com.joyboy.joyboydreamshops.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.joyboy.joyboydreamshops.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserId(Long userId);

}
