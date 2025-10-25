package com.example.EcommerceCar.services;


import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.Products;
import com.example.EcommerceCar.model.User;
import com.example.EcommerceCar.model.dtos.CarCreateDTO;
import com.example.EcommerceCar.repositories.CarRepositorie;
import com.example.EcommerceCar.repositories.ProductsRepositorie;
import com.example.EcommerceCar.security.UserSpringSecurity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CarService {

    @Autowired
    CarRepositorie carRepositorie;

    @Autowired
    ProductsRepositorie productsRepositorie;

    public Car findById(Long id){
        Optional<Car> car =  this.carRepositorie.findById(id);
        return car.orElseThrow(() -> new RuntimeException("Nenhum carrinho encontrado"));
    }

    @Transactional
    public Car createCar(User user){
        UserSpringSecurity userSpringSecurity = UserService.authenticated();
        if (Objects.isNull(userSpringSecurity)){
            throw new RuntimeException("Acesso negado");
        }
        if (Objects.isNull(user)){
            throw new RuntimeException("Usuario inválido");
        }

        Car car = new Car();
        car.setUser(user); // ✅ Setar o usuário

        return carRepositorie.save(car);
    }

    public List<Products>findAllById(Long id){
        UserSpringSecurity userSpringSecurity = UserService.authenticated(); // verificando se o usuario está autenticado
        if (Objects.isNull(userSpringSecurity) ){
            throw new RuntimeException("Acesso negado");
        }
        findById(id);
        List<Products> listProd = this.productsRepositorie.findByCars_Id(id);
        return listProd;
    }

   /* @Transactional
    public Car createCar(Car name){
        Car car = new Car();
        car.setName(name.getName());
        carRepositorie.save(car);

        return car;
    }
    */

    @Transactional
    public Car addProduct(Long id){
        UserSpringSecurity userSpringSecurity = UserService.authenticated(); // verificando se o usuario está autenticado
        if (Objects.isNull(userSpringSecurity) ){
            throw new RuntimeException("Acesso negado");
        }
        Products product = productsRepositorie.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto inexistente! Id do produto: " + id));
        Car carrinho = carRepositorie.findCarByUserId(userSpringSecurity.getId());

        if (Objects.isNull(carrinho)) {
            throw new RuntimeException("Carrinho não encontrado para o usuário " + userSpringSecurity.getId());
        }

        product.getCars().add(carrinho); // como eu não estou criando um product e nem alterando o mesmo, não preciso usar o save do product, o sprinf ja faz o cascade automatico
        carrinho.getProducts().add(product);
        carrinho = carRepositorie.save(carrinho);

        return carrinho;
    }




}
