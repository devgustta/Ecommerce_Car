package com.example.EcommerceCar.model.dtos;

import com.example.EcommerceCar.model.Order;
import com.example.EcommerceCar.model.Products;
import com.example.EcommerceCar.model.User;

import java.util.ArrayList;
import java.util.List;

public class CarCreateDTO {

    private Long id;


    private List<Products> products = new ArrayList<>();


    private User user;


    private List<Order> orders; // ❗ Mudei de "order" para "orders" (plural)


}
