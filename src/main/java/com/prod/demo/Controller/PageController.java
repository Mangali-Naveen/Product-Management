package com.prod.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
	
	@GetMapping("/products")
	public String home() {
		return "redirect:/admin_home.html";
	}
}
