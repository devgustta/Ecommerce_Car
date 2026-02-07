package com.example.EcommerceCar.services;


import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.CartItem;
import com.example.EcommerceCar.model.Products;
import com.example.EcommerceCar.model.User;
import com.example.EcommerceCar.model.dtos.CarCreateDTO;
import com.example.EcommerceCar.repositories.CarRepositorie;
import com.example.EcommerceCar.repositories.CartItemRepositorie;
import com.example.EcommerceCar.repositories.ProductsRepositorie;
import com.example.EcommerceCar.security.UserSpringSecurity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CarService {

    @Autowired
    CarRepositorie carRepositorie;

    @Autowired
    ProductsRepositorie productsRepositorie;

    @Autowired
    CartItemRepositorie cartItemRepositorie;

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


   /* @Transactional
    public Car createCar(Car name){
        Car car = new Car();
        car.setName(name.getName());
        carRepositorie.save(car);

        return car;
    }
    */

    // Passando o Id do produto como parametro
    @Transactional
    public Car addProduct(Long productId) {
        // 1. Usuário autenticado
        UserSpringSecurity userSpringSecurity = UserService.authenticated();
        if (Objects.isNull(userSpringSecurity)) {
            throw new RuntimeException("Acesso negado");
        }

        Long userId = userSpringSecurity.getId();

        // 2. Busca o produto
        Products product = productsRepositorie.findById(productId)
                .orElseThrow(() -> new RuntimeException("Produto inexistente! Id: " + productId));

        // 3. Busca o carrinho do usuário
        Car carrinho = carRepositorie.findCarByUserId(userId);
        if (Objects.isNull(carrinho)) {
            throw new RuntimeException("Carrinho não encontrado para o usuário " + userId);
        }

        // Garante que a lista de itens nunca seja null
        if (carrinho.getCartItems() == null) {
            carrinho.setCartItems(new ArrayList<>());
        }

        // 4. VERIFICA SE O PRODUTO JÁ ESTÁ NO CARRINHO
        Optional<CartItem> itemExistente = carrinho.getCartItems().stream()
                .filter(item -> productId.equals(item.getProduct().getId()))
                .findFirst();

        if (itemExistente.isPresent()) {
            // Produto já existe → só aumenta a quantidade
            CartItem item = itemExistente.get();
            item.setQuantity(item.getQuantity() + 1);
            cartItemRepositorie.save(item);
        } else {
            // Produto NÃO existe → cria novo item
            CartItem novoItem = new CartItem();
            novoItem.setProduct(product);
            novoItem.setQuantity(1);
            novoItem.setCar(carrinho); // relação bidirecional (se tiver)

            carrinho.getCartItems().add(novoItem);
            cartItemRepositorie.save(novoItem);
        }

        // 5. Atualiza o produto (se precisar adicionar referência ao carrinho)
        if (product.getCars() == null) {
            product.setCars(new ArrayList<>());
        }
        if (!product.getCars().contains(carrinho.getId())) {
            product.getCars().add(carrinho.getId());
        }

        // 6. Salva (só precisa salvar o carrinho, graças ao cascade)
        carrinho = carRepositorie.save(carrinho);
        productsRepositorie.save(product); // se precisar mesmo


        return carrinho;
    }



}
