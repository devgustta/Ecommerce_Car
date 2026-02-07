package com.example.EcommerceCar.repositories;

import com.example.EcommerceCar.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductsRepositorie extends JpaRepository<Products, Long> {

    @Query(value = "select * from products order by id limit 6", nativeQuery = true)
    List<Products>findSixElements();

    Optional<Products>findById(Long id);

    List<Products>findByCartItems_Id(Long Id);
}
