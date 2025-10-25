package com.example.EcommerceCar.services;

import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.Order;
import com.example.EcommerceCar.model.Products;
import com.example.EcommerceCar.repositories.CarRepositorie;
import com.example.EcommerceCar.repositories.OrderRepositorie;
import com.example.EcommerceCar.security.UserSpringSecurity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    OrderRepositorie orderRepositorie;

    @Autowired
    CarRepositorie carRepositorie;

    public Car findById(Long id){
        Optional<Car> car =  this.carRepositorie.findById(id);
        return car.orElseThrow(() -> new RuntimeException("Nenhum carrinho encontrado"));
    }

    @Transactional
    public Order order(Long id){
        UserSpringSecurity userSpringSecurity = UserService.authenticated();
        if (Objects.isNull(userSpringSecurity)){
            throw new RuntimeException("Acesso negado");
        }

        Car carrinhoOrder = findById(id);

        if (Objects.isNull(carrinhoOrder)){
            throw new RuntimeException("Carrinho Inexistente! id: " + id);
        }

        Order order = new Order();
        order.setId(null);
        order.setCarrinho(carrinhoOrder);
        order.setTimestamp(LocalDateTime.now());

        Long total = 1L;
        for (Products products : carrinhoOrder.getProducts()){
            total += products.getPrice();
        }
        order.setTotal(total);

        order = orderRepositorie.save(order);
        return order;
    }

    public Long getTotal(Long Id){
        UserSpringSecurity userSpringSecurity = UserService.authenticated();
        if (Objects.isNull(userSpringSecurity)){
            throw new RuntimeException("Acesso negado");
        }

        Order order = orderRepositorie.findById(Id).orElseThrow(() -> new RuntimeException("Nenhum Pedido Encontrado"));

        return order.getTotal();
    }

}
