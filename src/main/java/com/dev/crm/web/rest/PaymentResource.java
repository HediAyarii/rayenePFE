package com.dev.crm.web.rest;

import com.dev.crm.web.rest.dto.CreatePaymentIntentRequest;
import com.dev.crm.web.rest.dto.CreatePaymentIntentResponse;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payments")
@Tag(name = "Payments", description = "Stripe Payments API")
public class PaymentResource {

    @Value("${stripe.secret-key:}")
    private String stripeSecretKey;

    @Value("${stripe.public-key:}")
    private String stripePublicKey;

    @PostConstruct
    public void initStripe() {
        if (stripeSecretKey != null && !stripeSecretKey.isBlank()) {
            Stripe.apiKey = stripeSecretKey;
        }
    }

    @Operation(summary = "Create Stripe PaymentIntent")
    @PostMapping("/create-payment-intent")
    public ResponseEntity<?> createPaymentIntent(@Valid @RequestBody CreatePaymentIntentRequest request) throws StripeException {
        String currency = request.getCurrency() == null ? null : request.getCurrency().trim().toLowerCase();
        if (currency == null || currency.length() != 3) {
            return ResponseEntity.badRequest().body("invalid_currency: must be 3-letter ISO code");
        }
        if (request.getAmount() == null || request.getAmount() <= 0) {
            return ResponseEntity.badRequest().body("invalid_amount: must be > 0 (in smallest unit)");
        }
        // Basic minimum check for USD to avoid Stripe amount_too_small
        if ("usd".equals(currency) && request.getAmount() < 50) {
            return ResponseEntity.badRequest().body("amount_too_small: minimum for USD is 50 cents");
        }

        try {
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(request.getAmount())
                    .setCurrency(currency)
                    .setAutomaticPaymentMethods(
                            PaymentIntentCreateParams.AutomaticPaymentMethods.builder().setEnabled(true).build()
                    )
                    .build();

            PaymentIntent intent = PaymentIntent.create(params);
            return ResponseEntity.ok(new CreatePaymentIntentResponse(intent.getClientSecret()));
        } catch (StripeException e) {
            String code = e.getCode() != null ? e.getCode() : "unknown";
            return ResponseEntity.status(502).body("stripe_error: " + code + " - " + e.getMessage());
        }
    }

    @Operation(summary = "Get Stripe public key")
    @GetMapping("/public-key")
    public ResponseEntity<String> getPublicKey() {
        if (stripePublicKey == null || stripePublicKey.isBlank()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(stripePublicKey);
    }
}


