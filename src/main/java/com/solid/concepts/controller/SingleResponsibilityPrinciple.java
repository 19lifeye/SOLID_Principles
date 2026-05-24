package com.solid.concepts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.solid.concepts.service.SingleResponsibilityPrincipleService;

@RestController(value = "/SingleResponsibilityPrinciple")
@CrossOrigin
public class SingleResponsibilityPrinciple {

	
	@Autowired
	SingleResponsibilityPrincipleService singleResponsibilityPrincipleService;
	
	
	@PostMapping("/createSoftwareDevelopmentTeam")
	public List<String> createSoftwareDevelopmentTeam(){
		
		return singleResponsibilityPrincipleService.createSoftwareTeam();
	}
	
}
