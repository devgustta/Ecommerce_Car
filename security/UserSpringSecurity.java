package com.example.EcommerceCar.security;

import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.enume.ProfileUser;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

@NoArgsConstructor
@Getter
public class    UserSpringSecurity implements UserDetails {

    private Long id;
    private String email;
    private String password;
    private Collection<? extends GrantedAuthority> authorities;

    public UserSpringSecurity(Long id, String email, String password, Set<ProfileUser> profileUsers) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.authorities = profileUsers.stream()
                .map(x -> new SimpleGrantedAuthority(x.getDescription()))
                .collect(Collectors.toSet());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password; // retorna a senha real
    }

    @Override
    public String getUsername() {
        return email; // retorna o email como username
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // conta nunca expira
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // conta nunca é bloqueada
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // credenciais nunca expiram
    }

    @Override
    public boolean isEnabled() {
        return true; // conta sempre habilitada
    }

    /**
     * Verifica se o usuário possui uma determinada role
     */
    public boolean hasRole(ProfileUser profileUser) {
        return getAuthorities().contains(new SimpleGrantedAuthority(profileUser.getDescription()));
    }

}
