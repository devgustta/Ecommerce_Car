package com.example.EcommerceCar.services;

import com.example.EcommerceCar.model.User;
import com.example.EcommerceCar.repositories.UserRepositorie;
import com.example.EcommerceCar.security.UserSpringSecurity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    UserRepositorie userRepositorie;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = this.userRepositorie.findByEmail(email);
        if (Objects.isNull(user)) {
            throw new UsernameNotFoundException("Usuŕio não encontrado");
        }
        return new UserSpringSecurity(user.getId(), user.getEmail(), user.getPassword(), user.getProfiles());
    }
}
