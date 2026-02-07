package com.example.EcommerceCar.model.enume;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
public enum OrderStatus {
    PENDENTE("Pendente"),
    CANCELADO("Cancelado"),
    CONFIRMADO("Confirmado");

    private String status;
    OrderStatus(String status){
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
