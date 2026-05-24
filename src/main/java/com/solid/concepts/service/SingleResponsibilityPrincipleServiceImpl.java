package com.solid.concepts.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.solid.concepts.classes.BATeam;
import com.solid.concepts.classes.DevOpsEngineer;
import com.solid.concepts.classes.JavaAPIDeveloper;
import com.solid.concepts.classes.QATeam;
import com.solid.concepts.classes.ReactJSTeam;

@Service
public class SingleResponsibilityPrincipleServiceImpl implements SingleResponsibilityPrincipleService{

	@Override
	public List<String> createSoftwareTeam() {
		List<String> createdTeam = new ArrayList<>();
		
		BATeam baTeam = new BATeam();
		createdTeam.add(baTeam.addBATeam());
		
		createdTeam.add(new ReactJSTeam().addReactTeam());
		createdTeam.add(new JavaAPIDeveloper().addJavAPITeam());
		createdTeam.add(new DevOpsEngineer().addDevOpsTeam());
		createdTeam.add(new QATeam().addQATeam());
		
		return createdTeam;
	}

}
