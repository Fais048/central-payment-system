package com.validation.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private String userId;
    private Double amount;
    private String currency;
}