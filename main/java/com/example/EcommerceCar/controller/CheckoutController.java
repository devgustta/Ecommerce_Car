package com.example.EcommerceCar.controller;

import com.example.EcommerceCar.model.Car;
import com.example.EcommerceCar.model.Order;
import com.example.EcommerceCar.model.enume.OrderStatus;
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
import java.util.Objects;

@RestController
@RequestMapping("/api/checkout/")
public class CheckoutController {

    @Autowired
    OrderService orderService;

    @PostMapping("/checkout-session/{orderId}")
    public ResponseEntity<Map<String, String>> checkoutSession(@PathVariable Long orderId) throws Exception {

        Stripe.apiKey = "sk_test_51S2hZpB0YPfQ4kygiNr8d76qSUGUfRmEcgDeKRQUbtUvgQFSmyHYT6jzqKQElMutJbV7fXt5FjfwrZdiwvS8oSVQ00375Hucrx";

        Order order = orderService.findOrderById(orderId); // crie esse método se não tiver
        if (order == null || order.getStatus() != OrderStatus.PENDENTE) {
            throw new RuntimeException("Pedido inválido ou já pago");
        }

        SessionCreateParams params = SessionCreateParams.builder()
                .addLineItem(
                        SessionCreateParams.LineItem.builder()
                                .setQuantity(1L)
                                .setPriceData(
                                        SessionCreateParams.LineItem.PriceData.builder()
                                                .setCurrency("brl")
                                                .setUnitAmount(order.getTotal()) // já em centavos?
                                                .setProductData(
                                                        SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                .setName("Pedido #" + order.getId())
                                                                .build()
                                                )
                                                .build()
                                )
                                .build()
                )
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:4242/redirect/sucesso?orderId=" + order.getId())
                .setCancelUrl("http://localhost:4242/redirect/cancelado")
                // ESSAS DUAS LINHAS SÃO O SEGREDO
                .putMetadata("order_id", order.getId().toString())
                .setClientReferenceId(order.getId().toString()) // opcional, mas recomendado
                .build();

        Session session = Session.create(params);

        Map<String, String> responseData = new HashMap<>();
        responseData.put("url", session.getUrl());
        return ResponseEntity.ok(responseData);
    }
}
