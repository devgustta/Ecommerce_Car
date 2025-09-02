package com.example.EcommerceCar.repositories;

import com.example.EcommerceCar.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarRepositorie extends JpaRepository<Car, Long> {

    Car findCarByUserId(Long id);

}
