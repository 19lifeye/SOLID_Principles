package com.solid.concepts.classes;

public class UPIPaymentProcessor extends PaymentProcessor{
	@Override
	public String processPayment(long amount) {
		// TODO Auto-generated method stub
		System.out.println("Processing UPI payment of Rupee " + amount);
		return "Processing UPI payment of Rupee " + amount;
	}
}
