package com.LearnSpring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
	
	@GetMapping("/Order")
	static String getOrder() {
		return ("Order History");
	}
	
	@PostMapping("/order")
	String saveOrder() {
		return "Order Saved";
	}
}
