package com.payment.service;

import org.springframework.stereotype.Service;

import com.payment.dto.PaymentEvent;
import com.payment.dto.PaymentRequest;
import com.payment.dto.ValidationResponse;
import com.payment.entity.PaymentEntity;
import com.payment.kafka.PaymentProducer;
import com.payment.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository repository;
	private final ValidationClient validationClient;
	private final PaymentProducer producer;

    public PaymentServiceImpl(PaymentRepository repository, ValidationClient validationClient,PaymentProducer producer) {
    	this.repository = repository;
        this.validationClient=validationClient;
        this.producer = producer;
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

        PaymentEntity savedPayment= repository.save(payment);
        
        PaymentEvent event = PaymentEvent.builder()
                .paymentId(savedPayment.getId())
                .userId(savedPayment.getUserId())
                .amount(savedPayment.getAmount())
                .status(savedPayment.getStatus())
                .build();

        producer.sendEvent(event);
        
        return savedPayment;
	}

}

