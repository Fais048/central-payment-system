package com.payment.service;

import org.springframework.stereotype.Service;

import com.payment.DTO.PaymentRequest;
import com.payment.DTO.ValidationResponse;
import com.payment.entity.PaymentEntity;
import com.payment.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository repository;
	private final ValidationClient validationClient;

    public PaymentServiceImpl(PaymentRepository repository, ValidationClient validationClient) {
        this.repository = repository;
        this.validationClient=validationClient;
    }
    
	@Override
	public PaymentEntity createPayment(PaymentRequest request) {
		
		if (request.getAmount() <= 0) {
            throw new RuntimeException("Invalid amount");
        }
		ValidationResponse response =validationClient.validate(request);
		
		if (!response.isValid()) {
            throw new RuntimeException("Validation failed: " + response.getMessage());
        }
		
	
	    PaymentEntity payment = PaymentEntity.builder()
                .userId(request.getUserId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status("CREATED")
                .build();

        return repository.save(payment);
	}

}
