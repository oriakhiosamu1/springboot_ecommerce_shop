package com.joyboy.joyboydreamshops.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joyboy.joyboydreamshops.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Category findByName(String category);

    boolean existsByName(String name);

}