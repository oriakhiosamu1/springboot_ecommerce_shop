package com.joyboy.joyboydreamshops.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.joyboy.joyboydreamshops.Exception.AlreadyExistException;
import com.joyboy.joyboydreamshops.Exception.CategoryNotFoundException;
import com.joyboy.joyboydreamshops.Repository.CategoryRepository;
import com.joyboy.joyboydreamshops.model.Category;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(()-> new CategoryNotFoundException("Category does not exist"));
    }

    @Override
    public Category getCategoryByName(String name) {
        return categoryRepository.findByName(name);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category addCategory(Category category) {
        return java.util.Optional.ofNullable(category).filter(c -> !categoryRepository.existsByName(c.getName()))
            .map(categoryRepository :: save)
            .orElseThrow(()-> new AlreadyExistException("Category does not exist"));
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        return java.util.Optional.ofNullable(getCategoryById(id)).map(oldCategory -> {
            oldCategory.setName(category.getName());
            return categoryRepository.save(oldCategory);
        }).orElseThrow(()-> new CategoryNotFoundException("Category does not exist"));
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.findById(id)
            .ifPresentOrElse(categoryRepository :: delete, ()-> new CategoryNotFoundException("Category does not exist"));
    }

}
