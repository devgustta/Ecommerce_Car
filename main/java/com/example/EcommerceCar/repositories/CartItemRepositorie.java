package com.example.EcommerceCar.repositories;

import com.example.EcommerceCar.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Calendar;

public interface CartItemRepositorie extends JpaRepository<CartItem, Long> {
}
