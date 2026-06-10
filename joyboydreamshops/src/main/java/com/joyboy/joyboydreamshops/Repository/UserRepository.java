package com.joyboy.joyboydreamshops.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.joyboy.joyboydreamshops.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    User findByEmail(String email);

}
