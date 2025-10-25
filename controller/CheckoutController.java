package com.example.EcommerceCar.controller;

import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.Order;
import com.example.EcommerceCar.services.CarService;
import com.example.EcommerceCar.services.OrderService;
import com.stripe.Stripe;
import com.stripe.model.Review;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/checkout/")
public class CheckoutController {

    @Autowired
    OrderService orderService;

    @PostMapping("/checkout-session/{Id}")
    public ResponseEntity<Map<String, String>> checkoutSession(@Valid @PathVariable long Id) throws Exception{
        Stripe.apiKey = "${stripe.secret}";

            Long total = orderService.getTotal(Id);

            SessionCreateParams params = // fazendo a stripe criar uma sessão (cria uma página pronta
            SessionCreateParams.builder()
                    .addLineItem( // adicionando itens ao pedido (no nosso caso não temos os produtos separados, vai ser um valor total para todos os produtos do pedido)
                            SessionCreateParams.LineItem.builder()
                                    .setQuantity(1L) // Quantidade
                                    .setPriceData(
                                            SessionCreateParams.LineItem.PriceData.builder()
                                                    .setCurrency("brl") // moeda
                                                    .setUnitAmount(total) // valor em centavos
                                                    .setProductData(
                                                            SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                    .setName("Pedido do cliente") // nome do produto
                                                                    .build()
                                                    )
                                                    .build()
                                    )
                                    .build()
                    )
                    .setMode(SessionCreateParams.Mode.PAYMENT) // modo de pagamento PAYMENT(apenas uma unica cobranca na hora de comprar o produto)
                    .setSuccessUrl("http://localhost:4242/redirect/sucesso")
                    .setCancelUrl("http://localhost:4242/redirect/cancelado")
                    .build();

        Session session = Session.create(params);

        Map<String, String> responseData = new HashMap<>();
        responseData.put("url", session.getUrl());

        return ResponseEntity.ok(responseData);
    }
}
