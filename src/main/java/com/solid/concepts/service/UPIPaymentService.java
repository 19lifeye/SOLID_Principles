package com.solid.concepts.service;

import org.springframework.stereotype.Service;

@Service("UPI")
public class UPIPaymentService implements PaymentService{

	@Override
	public String processPayment(long amount) {
		System.out.println("Processing UPI payment of Rupee " + amount);
		return "Processing UPI payment of Rupee " + amount;
	}

}
