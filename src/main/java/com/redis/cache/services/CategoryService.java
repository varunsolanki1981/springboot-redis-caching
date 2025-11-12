package com.redis.cache.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.redis.cache.models.Category;
import com.redis.cache.models.dtos.CreateCategoryDto;
import com.redis.cache.repositories.CategoryRepository;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category create(CreateCategoryDto createCategoryDto) {
        return categoryRepository.save(createCategoryDto.toCategory());
    }

    public List<Category> findAll() {
        return categoryRepository.findAllByIdGreaterThanOrderByIdDesc(0);
    }

    public Optional<Category> findByName(String name) {
        return categoryRepository.findByName(name);
    }
}