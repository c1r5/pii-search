package com.search.pii.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search")
public class SearchController {
  
  @GetMapping
  public ResponseEntity<SearchResultDTO> basicSearch(
    @RequestParam() Optional<String> cpf,
    @RequestParam() Optional<String> name,
    @RequestParam() Optional<String> birthdate
  ) {
    
    List<Optional<String>> params = new ArrayList<>(List.of(cpf, name, birthdate));
    var builder = SearchResultDTO.builder();
    
    if (params.stream().allMatch(Optional::isEmpty)) {
    	builder.error("fields cannot be empty");
    	SearchResultDTO result = builder.build();
    	return ResponseEntity.badRequest().body(result);
    }
    
    SearchResultDTO resultDTO = builder.build();
    
	return ResponseEntity.ok(resultDTO);
  }
}
