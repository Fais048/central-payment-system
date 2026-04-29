package com.validation.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.validation.dto.PaymentRequest;
import com.validation.dto.ValidationResponse;

@RestController
@RequestMapping("/validate")
public class ValidationController {

    @PostMapping
    public ValidationResponse validate(@RequestBody PaymentRequest request) {

        if (request.getAmount() > 10000) {
            return new ValidationResponse(false, "Amount exceeds limit");
        }

        return new ValidationResponse(true, "Valid");
    }
}
