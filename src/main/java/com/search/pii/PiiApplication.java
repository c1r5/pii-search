package com.search.pii;

import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class PiiApplication {

  public static void main(String[] args) {
    ApplicationContext context = SpringApplication.run(PiiApplication.class, args);

  }

  @GetMapping("/")
  public ResponseEntity<Map<String, Object>> root() {
    return ResponseEntity.ok(Map.of("error", "nothing to see here"));
  }

}
