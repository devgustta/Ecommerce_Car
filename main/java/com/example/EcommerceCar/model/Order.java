package com.example.EcommerceCar.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "orders")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timestamp;

    private Double total;

    @ManyToOne
    @JoinColumn(name = "carrinho_id") // ✅ Nome da coluna FK na tabela Order
    @JsonIgnore // maneira de evitar o loop no resultado devido a problema na serialização
    private Car carrinho; // ✅ Campo referenciado no "mappedBy" da classe Car
}