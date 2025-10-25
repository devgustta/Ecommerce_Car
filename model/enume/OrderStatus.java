package com.example.EcommerceCar.model.enume;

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
