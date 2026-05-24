package com.solid.concepts.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.solid.concepts.classes.CreditCardPaymentProcessor;
import com.solid.concepts.classes.PaymentProcessor;
import com.solid.concepts.classes.UPIPaymentProcessor;

@Service
public class OpenClosedPrincipleImpl implements OpenClosedPrinciple {

//	CreditCardPaymentProcessor creditCardPaymentProcessor = new CreditCardPaymentProcessor();
//	UPIPaymentProcessor paymentProcessor = new UPIPaymentProcessor();

	@Autowired
    private ApplicationContext context;
	
	@Override
	public List<String> processPayment(String paymentMethod, long amount) {
		// TODO Auto-generated method stub
		List<String> list = new ArrayList<>();
		
//		list.add(processPayment(creditCardPaymentProcessor, 500));
//		
//		list.add(processPayment(paymentProcessor, amount));
		
		PaymentService paymentService = (PaymentService) context.getBean(paymentMethod);
		
		list.add(paymentService.processPayment(amount));

		
		return list;
	}

//	public static String processPayment(PaymentProcessor processor, long amount) {
//		return processor.processPayment(amount);
//	}

}
