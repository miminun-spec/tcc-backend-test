package com.example.tcc.service.impl;

import com.example.tcc.model.Products;
import com.example.tcc.repository.ProductRepository;
import com.example.tcc.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    ProductRepository productRepository;

    @Override
    public boolean addData(String productCode) {
        Products product = Products.builder().productCode(productCode).date(LocalDateTime.now()).build();
        Optional<Products> findProduct = productRepository.findByProductCode(productCode);
        if (findProduct.isPresent()) {
            return false;
        } else {
            productRepository.save(product);
            return true;
        }
    }

    @Override
    public List<Products> getData() {
        return productRepository.findAll();
    }

    @Override
    public boolean deleteData(String productCode) {
        productRepository.deleteByProductCode(productCode);
        return true;
    }
}
