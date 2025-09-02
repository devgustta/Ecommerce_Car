package com.example.EcommerceCar.controller;

import com.example.EcommerceCar.model.User;
import com.example.EcommerceCar.model.dtos.UserCreateDTO;
import com.example.EcommerceCar.model.dtos.UserUpdateDTO;
import com.example.EcommerceCar.repositories.UserRepositorie;
import com.example.EcommerceCar.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    UserRepositorie userRepositorie;

    @PostMapping
    public ResponseEntity<Void> createUser(@Valid @RequestBody UserCreateDTO obj){
        System.out.println("=== CONTROLLER CHAMADO ===");
        System.out.println("DTO recebido: " + obj.getName() + " - " + obj.getEmail());

        User user = this.userService.fromDTO(obj);
        User newUser = this.userService.createUser(user);

        System.out.println("Usuario criado com ID: " + newUser.getId());

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(newUser.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateUser(@Valid @RequestBody UserUpdateDTO obj, @PathVariable Long id){
        obj.setId(id);
        User user = this.userService.fromDTO(obj);
        userService.updateUser(user, id);

        return ResponseEntity.noContent().build();
    }

}
