package com.payment.service;

import org.springframework.stereotype.Service;

import com.payment.dto.PaymentRequest;
import com.payment.entity.PaymentEntity;


public interface PaymentService {
	PaymentEntity createPayment(PaymentRequest request);
}