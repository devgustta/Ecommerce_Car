package com.example.EcommerceCar.controller;

import com.example.EcommerceCar.model.Products;
import com.example.EcommerceCar.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductService productService;

    @GetMapping("")
    public ResponseEntity<List<Products>> listProducts(){
        List<Products> productsList = productService.loadProducts();

        return ResponseEntity.ok().body(productsList);
    }
}
