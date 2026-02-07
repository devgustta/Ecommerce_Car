package com.example.EcommerceCar.controller;

import com.example.EcommerceCar.model.Order;
import com.example.EcommerceCar.model.enume.OrderStatus;
import com.example.EcommerceCar.repositories.OrderRepositorie;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.net.Webhook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.stripe.model.checkout.*;

@RestController
@RequestMapping("/stripe/webhook")
public class StripeWebhookController {

    @Autowired
    OrderRepositorie orderRepositorie;

    private String webhookSecret = "whsec_652e7deef3e6dc8aa2247eed52659d019697dbed40b457be15227ba1ee340dd8";

    @PostMapping
    public ResponseEntity<String> handle(@RequestBody String payload,
                                         @RequestHeader("Stripe-Signature") String sigHeader) throws SignatureVerificationException {
        Event event = null;
         try {
             event = Webhook.constructEvent(payload, sigHeader, webhookSecret);
         } catch (Exception e) {
             System.out.println(e);
         }

        if ("checkout.session.completed".equals(event.getType())) {
            Session session = (Session) event.getDataObjectDeserializer().getObject().orElse(null);
            if (session != null) {
                String orderId = session.getMetadata().get("order_id");
                if (orderId != null) {
                    Order order = orderRepositorie.findById(Long.parseLong(orderId)).orElse(null);
                    if (order != null) {
                        order.setStatus(OrderStatus.CONFIRMADO);
                        orderRepositorie.save(order);
                        System.out.println("PEDIDO " + orderId + " FORÇADO COMO CONFIRMADO!!!");
                    }
                }
            }
        }

        return ResponseEntity.ok("OK");
    }
}