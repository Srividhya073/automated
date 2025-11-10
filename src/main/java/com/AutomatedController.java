package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class AutomatedController {
	@GetMapping(value = "/login")
	public String getAccess() {
		boolean password = true;
		if (password == true) {
			return "Access don";
		} else {
			return "Access Denied";
		}
	}
}

