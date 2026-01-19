package com.example.ecommerce.webhook;

import com.example.ecommerce.dto.PaymentWebhookRequest;
import com.example.ecommerce.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/payment")
public class PaymentWebhookController {

    private final PaymentService paymentService;

    public PaymentWebhookController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // POST /api/webhooks/payment
    @PostMapping
    public String handleWebhook(@RequestBody PaymentWebhookRequest request) {
        paymentService.handlePaymentWebhook(
                request.getPaymentId(),
                request.getStatus()
        );
        return "Webhook processed";
    }
}
