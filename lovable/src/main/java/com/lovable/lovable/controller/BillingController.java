package com.lovable.lovable.controller;


import com.lovable.lovable.service.BillingService;
import com.stripe.StripeClient;
import com.stripe.model.Event;
import com.stripe.model.EventDataObjectDeserializer;
import com.stripe.model.StripeObject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jdk.jfr.Name;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.stream.Collectors;

@RequestMapping
@RestController
@RequiredArgsConstructor
public class BillingController {
    @Value("${payments.stripe.webhookKey}")
    private  String stripeWebHookSecretKey;
    private final StripeClient stripeClient;
    private final BillingService billingService;
    @PostMapping("/webhooks/payments")
    public ResponseEntity<?> handleStripWebhookEvents (HttpServletRequest request, @RequestBody String payload){

        String sigHeader = request.getHeader("Stripe-Signature");
        Event event = null;
        try {
            event = stripeClient.constructEvent(
                    payload, sigHeader, stripeWebHookSecretKey
            );
        } catch (Exception e) {
            throw new RuntimeException("Stripe event parsing failed "+e.getMessage());
        }
        EventDataObjectDeserializer dataObjectDeserializer = event.getDataObjectDeserializer();
        StripeObject stripeObject = null;
        if (dataObjectDeserializer.getObject().isPresent()) {
            stripeObject = dataObjectDeserializer.getObject().get();
        } else {
            throw new RuntimeException("Stripe event parsing failed due to mismatch in api versioning");
        }
        System.out.println(event.getType());
        billingService.handleWebHooksPaymentService(event.getType(),stripeObject);
    return ResponseEntity.ok("");
    }
}
