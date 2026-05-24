package com.solid.concepts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController(value = "/OpenClosedPrinciple")
@CrossOrigin
public class OpenClosedPrinciple {
	
	@Autowired
	private com.solid.concepts.service.OpenClosedPrinciple openClosedPrinciple;

	@PostMapping("/processProductPayment/{paymentMethod}/{amount}")
	public List<String> processProductPayment(@PathVariable String paymentMethod,@PathVariable long amount){
		return openClosedPrinciple.processPayment(paymentMethod, amount);
	}
	
}
