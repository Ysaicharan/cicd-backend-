package com.klu.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
@CrossOrigin("*")

public class ArithmaticCalc {

	@GetMapping("add/{A}/{B}")
	public String add(@PathVariable("A") int a, @PathVariable("B") int b) {
		return "Addition of 2 numbers = "+(a+b);
	}
	@GetMapping("sub/{A}/{B}")
	public String sub(@PathVariable("A") int a, @PathVariable("B") int b) {
		return "Difference of 2 numbers = "+(a-b);
	}
	@GetMapping("pro/{A}/{B}")
	public String pro(@PathVariable("A") int a, @PathVariable("B") int b) {
		return "Product of 2 numbers = "+(a*b);
	}
	@GetMapping("div/{A}/{B}")
	public String div(@PathVariable("A") int a, @PathVariable("B") int b) {
		return "Division of 2 numbers = "+(a/b);
	}
	@GetMapping("hello")
	public String hello() {
		return "HEllo world";
	}
}
