package com.example.EcommerceCar.services;

import com.example.EcommerceCar.model.*;
import com.example.EcommerceCar.model.enume.OrderStatus;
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

    @Autowired
    UserService userService;

    public Car findById(Long id){
        Optional<Car> car =  this.carRepositorie.findById(id);
        return car.orElseThrow(() -> new RuntimeException("Nenhum carrinho encontrado"));
    }

    public Order findOrderById(Long id){
        Optional<Order> order =  this.orderRepositorie.findById(id);
        return order.orElseThrow(() -> new RuntimeException("Nenhum carrinho encontrado"));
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
        order.setStatus(OrderStatus.PENDENTE);

        Long total = 1L;
        Products products;

        for (CartItem cartItem : carrinhoOrder.getCartItems()){
            products = cartItem.getProduct();
            if(cartItem.getQuantity() > 1){
                total += products.getPrice() * cartItem.getQuantity();
            }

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

        // retorna a variavel do valor total que salvamos quando geramos um pedido novo
        return order.getTotal();
    }

    public Order findPendentOrder(){
        UserSpringSecurity userSpringSecurity = UserService.authenticated();
        if (Objects.isNull(userSpringSecurity)){
            throw new RuntimeException("Acesso negado");
        }

        Long idUser = userSpringSecurity.getId();
        Order pendentOrder = null;
        try{
           User user = userService.findById(idUser);
           for(Order order: user.getCarrinho().getOrders()){
               if(order.getStatus().equals(OrderStatus.PENDENTE)){
                   pendentOrder = order;
                   break;
               }
           }
        } catch (RuntimeException e) {
            System.out.println(e);
        }
        return pendentOrder;
    }

}
