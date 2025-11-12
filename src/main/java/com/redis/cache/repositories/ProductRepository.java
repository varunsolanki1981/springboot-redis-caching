package com.redis.cache.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.redis.cache.models.Product;

@Repository
public interface ProductRepository extends CrudRepository<Product, Long> {
    List<Product> findAllByIdGreaterThanOrderByIdDesc(long id);

    Optional<Product> findByName(String name);
}
