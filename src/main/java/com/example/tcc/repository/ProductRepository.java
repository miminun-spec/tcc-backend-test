package com.example.tcc.repository;

import com.example.tcc.model.Products;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ProductRepository extends MongoRepository<Products, Integer> {
    void deleteByProductCode(String productCode);
    Optional<Products> findByProductCode(String productCode);
}
