package com.example.EcommerceCar.controller;


import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.Order;
import com.example.EcommerceCar.services.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("/{id}")
    public ResponseEntity<Car> generateOrder(@Valid @PathVariable Long id){

        Order order = orderService.order(id);

        return ResponseEntity.ok().body(order.getCarrinho());
    }

}
