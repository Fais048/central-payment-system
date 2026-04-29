package com.notification.dto;

import lombok.Data;

@Data
public class PaymentEvent {
    private Long paymentId;
    private String userId;
    private Double amount;
    private String status;
}