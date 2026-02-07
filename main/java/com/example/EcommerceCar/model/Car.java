package com.example.EcommerceCar.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Table(name = "car_ecommerce")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true)
    private Long id;

    @OneToMany(mappedBy = "car")
    private List<CartItem> cartItems = new ArrayList<>();

    @OneToOne(mappedBy = "carrinho") // ✅ MappedBy aponta para o campo "carrinho" em User
    private User user;

    @OneToMany(mappedBy = "carrinho") // ✅ Correto: aponta para o campo "carrinho" em Order
    private List<Order> orders = new ArrayList<>();


}