package com.example.Modulo3_Proyecto1.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
	
	@GetMapping("/bandas")
	public String bandas() {
		return "bandas";
	}
	
	@GetMapping("/historia")
	public String historia() {
		return "historia";
	}
	
	@GetMapping("/index")
	public String index() {
		return "index";
	}
}