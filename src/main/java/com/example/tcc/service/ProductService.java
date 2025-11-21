package com.example.tcc.service;

import com.example.tcc.model.Products;

import java.util.List;

public interface ProductService {
    boolean addData(String productCode);
    List<Products> getData();
    boolean deleteData(String productCode);
}
