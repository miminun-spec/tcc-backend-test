package com.example.tcc.controller;

import com.example.tcc.model.Products;
import com.example.tcc.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping(value = "products")
public class ProductsController {
    @Autowired
    ProductService productService;

    @PostMapping("add")
    public ResponseEntity<Boolean> addProduct(
            @RequestParam(value = "productCode") String productCode
    ) {
        return ResponseEntity.ok(productService.addData(productCode));
    }

    @GetMapping("get")
    public ResponseEntity<List<Products>> getProduct(
    ) {
        return ResponseEntity.ok(productService.getData());
    }

    @DeleteMapping("delete")
    public ResponseEntity<Boolean> deleteProduct(
            @RequestParam(value = "productCode") String productCode
    ) {
        return ResponseEntity.ok(productService.deleteData(productCode));
    }

}
