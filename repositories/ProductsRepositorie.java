package com.example.EcommerceCar.repositories;

import com.example.EcommerceCar.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductsRepositorie extends JpaRepository<Products, Long> {
    Optional<Products> findById(Long id);
    List<Products> findByCars_Id(Long Id);
}
