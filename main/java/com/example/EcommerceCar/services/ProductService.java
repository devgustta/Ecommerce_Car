package com.example.EcommerceCar.services;

import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.Products;
import com.example.EcommerceCar.repositories.ProductsRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductsRepositorie productsRepositorie;

    @Autowired
    CarService carService;

    public Products findById(Long id){
        Optional<Products> products = productsRepositorie.findById(id);
        return products.orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public void delete(Long id){
        findById(id);
        productsRepositorie.deleteById(id);
    }

    @Transactional
    public Products updateProduct(Products product){
        Products obj = findById(product.getId());
        obj.setName(product.getName());
        obj.setPrice(product.getPrice());
        productsRepositorie.save(obj);

        return obj;
    }

    public List<Products>loadProducts(){
        List<Products> productsList = productsRepositorie.findSixElements();

        return productsList;
    }


}
