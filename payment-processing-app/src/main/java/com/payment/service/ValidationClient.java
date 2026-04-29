package com.payment.service;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.reactive.function.client.WebClient;

import com.payment.dto.PaymentRequest;
import com.payment.dto.ValidationResponse;

@Component
public class  ValidationClient {
	
	private final WebClient webClient;

    public ValidationClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public ValidationResponse validate(PaymentRequest request) {

        return webClient.post()
                .uri("/validate")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(ValidationResponse.class)
                .block(); // blocking for now (simple flow)
    }
}