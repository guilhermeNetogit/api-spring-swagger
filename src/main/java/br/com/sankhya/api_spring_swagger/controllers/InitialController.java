package br.com.sankhya.api_spring_swagger.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InitialController {
	
	@GetMapping
	public String inicio() {
		return "Willkommen zu meiner Webanwendung – Spring Boot";
	}
}
