package com.search.pii;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class PiiApplication {

	public static void main(String[] args) {
		SpringApplication.run(PiiApplication.class, args);
	}
	
	@GetMapping("/")
	public ResponseEntity<String> root() {
		return ResponseEntity.ok("nothing to see here");
	}

}
