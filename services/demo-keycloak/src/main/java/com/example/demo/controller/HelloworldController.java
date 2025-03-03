package com.example.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/hello")
public class HelloworldController {
	@GetMapping
	@PreAuthorize("hasRole('hello-world-access')")
	public Mono<String> helloWorld() {
		return Mono.just("Hello World");
	}
}
