package com.example.EcommerceCar.controller;


import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.Products;
import com.example.EcommerceCar.services.CarService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/car")
public class CarController {

    @Autowired
    CarService carService;

    @GetMapping("/product/{id}")
    public ResponseEntity<List<Products>> listAllProducts(@PathVariable Long id){
        List<Products> list = this.carService.findAllById(id);

        return ResponseEntity.ok().body(list);
    }

    // mexer nessa rota, quando estiver implementado autenticação do usuario para pegar o id do usuario autenticado
    @PostMapping("/{id}")
    public ResponseEntity<Car> addProduct(@PathVariable Long id){
        Car obj = this.carService.addProduct(id);

        return ResponseEntity.ok().body(obj);
    }

    /*@PostMapping("/create")
    public ResponseEntity<Car> create(@Valid @RequestBody Car name){
        Car car = this.carService.createCar(name);

        return ResponseEntity.ok().body(car);
    }
     */

}
