package com.example.EcommerceCar.model;

import com.example.EcommerceCar.model.enume.ProfileUser;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class User {

    /*
    * adicionar ao usuario cpf, e endereco
    *
    * e criar um model seller(vendedor)
    * */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    @Column(unique = true)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false)
    @NotBlank
    @Size(min = 8, max = 80)
    private String password;

    @OneToOne
    @JsonIgnore
    @JoinColumn(name = "cart_Id") // ✅ Coluna FK na tabela User
    private Car carrinho;

    @Column(name = "profile")
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_profile")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Set<Integer> profiles = new HashSet<>();

    public Set<ProfileUser> getProfiles() {
        return this.profiles.stream().map(ProfileUser::toEnum).collect(Collectors.toSet());
    }

    public void addProfile(ProfileUser profileUser) {
        this.profiles.add(profileUser.getCode());
    }
}
