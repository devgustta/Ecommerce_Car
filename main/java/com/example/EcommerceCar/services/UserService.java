package com.example.EcommerceCar.services;

import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.User;
import com.example.EcommerceCar.model.dtos.UserCreateDTO;
import com.example.EcommerceCar.model.dtos.UserUpdateDTO;
import com.example.EcommerceCar.model.enume.ProfileUser;
import com.example.EcommerceCar.repositories.CarRepositorie;
import com.example.EcommerceCar.repositories.UserRepositorie;
import com.example.EcommerceCar.security.UserSpringSecurity;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class UserService {

    @Autowired
    UserRepositorie userRepositorie;

    @Autowired
    CarRepositorie carRepositorie;

    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;

    public User findById(Long id){
        UserSpringSecurity userSpringSecurity = authenticated();
        if(!Objects.nonNull(userSpringSecurity) || !(userSpringSecurity.hasRole(ProfileUser.USER) || userSpringSecurity.hasRole(ProfileUser.ADMIN))){
            throw new RuntimeException("Acesso negado");
        }
        Optional<User> user = userRepositorie.findById(id);
        return user.orElseThrow(() -> new RuntimeException("Nenhum usuario encontrado com esse Id"));
    }

    @Transactional
    public User createUser(User obj) {
        obj.setId(null);
        obj.setPassword(this.bCryptPasswordEncoder.encode(obj.getPassword()));

        User savedUser = userRepositorie.save(obj);

        Car carrinho = new Car();
        carrinho.setUser(savedUser);
        carrinho = carRepositorie.save(carrinho);


        // 3. Atualiza o usuário com o carrinho
        savedUser.setCarrinho(carrinho);
        User finalUser = userRepositorie.save(savedUser);

        return finalUser;
    }

    @Transactional
    public User updateUser(User user, Long id){
        User obj = findById(id);
        obj.setName(user.getName());
        obj.setEmail(user.getEmail());
        obj.setPassword(user.getPassword());

        return userRepositorie.save(obj);
    }

    public User fromDTO(@Valid UserCreateDTO obj){
        User user = new User();
        user.setName(obj.getName());
        user.setEmail(obj.getEmail());
        user.setPassword(obj.getPassword());
        user.setProfiles(Stream.of(ProfileUser.USER.getCode()).collect(Collectors.toSet()));
        return user;
    }

    public User fromDTO(@Valid UserUpdateDTO obj){
        User user = new User();
        user.setId(obj.getId());
        user.setPassword(obj.getPassword());
        return user;
    }

    public static UserSpringSecurity authenticated() {
        try {
            return (UserSpringSecurity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        } catch (Exception e) {
            return null;
        }
    }

}
