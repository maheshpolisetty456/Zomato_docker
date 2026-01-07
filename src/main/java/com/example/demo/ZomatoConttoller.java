package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ZomatoConttoller {

	
	@GetMapping("/zomato")
	
	public String getZomoto() {
		return "Zomato order is getting storing= in the Docker";
	}
}
