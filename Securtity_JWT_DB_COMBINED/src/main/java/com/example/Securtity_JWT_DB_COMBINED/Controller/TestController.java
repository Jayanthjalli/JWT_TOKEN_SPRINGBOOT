package com.example.Securtity_JWT_DB_COMBINED.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

	@GetMapping("/user")
	public String user() {
		return "User API Accessed";
	}

	@GetMapping("/admin")
	public String admin() {
		return "Admin API Accessed";
	}
}
