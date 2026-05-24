package com.solid.concepts.classes;

public class CreditCardPaymentProcessor extends PaymentProcessor{

	@Override
	public String processPayment(long amount) {
		// TODO Auto-generated method stub
		System.out.println("Processing credit card payment of Rupee " + amount);
		return "Processing credit card payment of Rupee " + amount;
	}
}
