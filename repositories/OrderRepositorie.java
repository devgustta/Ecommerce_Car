package com.example.EcommerceCar.repositories;

import com.example.EcommerceCar.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepositorie extends JpaRepository<Order, Long> {

}
