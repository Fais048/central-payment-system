package com.payment.DTO;

import lombok.Data;

@Data
public class ValidationResponse {
    private boolean valid;
    private String message;
}