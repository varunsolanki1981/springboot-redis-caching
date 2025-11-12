package com.redis.cache.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.redis.cache.models.Category;

@Repository
public interface CategoryRepository extends CrudRepository<Category, Long> {
    List<Category> findAllByIdGreaterThanOrderByIdDesc(long id);

    Optional<Category> findById(long id);

    Optional<Category> findByName(String name);
}
