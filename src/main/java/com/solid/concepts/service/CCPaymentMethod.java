package com.solid.concepts.service;

import org.springframework.stereotype.Service;

@Service("CC")
public class CCPaymentMethod implements PaymentService {

	@Override
	public String processPayment(long amount) {
		System.out.println("Processing CC payment of Rupee " + amount);
		return "Processing CC payment of Rupee " + amount;
	}
	
}
