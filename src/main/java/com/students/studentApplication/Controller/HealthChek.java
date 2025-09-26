package com.students.studentApplication.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthChek {
	@GetMapping("/check")
	public String method() {
		return "Running Success";
	}
}
