package com.payment.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PaymentRequest {
	
	@NotNull
	private String userId;
	
	@NotNull
	@Positive
	private Double amount;
	
	@NotNull
	private String currency;
	

}
