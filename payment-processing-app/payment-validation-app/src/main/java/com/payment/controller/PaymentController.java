package com.payment.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payment.DTO.PaymentRequest;
import com.payment.entity.PaymentEntity;
import com.payment.service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public PaymentEntity createPayment(@Valid @RequestBody PaymentRequest request) {
        return service.createPayment(request);
    }
    
    @PostMapping("/validate")
    public Map<String, Object> validate(@RequestBody PaymentRequest request) {

        Map<String, Object> response = new HashMap<>();

        if (request.getAmount() > 10000) {
            response.put("valid", false);
            response.put("message", "Amount exceeds limit");
        } else {
            response.put("valid", true);
            response.put("message", "Valid");
        }

        return response;
    }
}