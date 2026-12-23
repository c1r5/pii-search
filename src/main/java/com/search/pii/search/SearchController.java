package com.search.pii.search;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.search.pii.domain.models.BasicModel;
import com.search.pii.domain.services.ISearchService;

@RestController
@RequestMapping("/search")
public class SearchController {

	@Autowired
	private final ISearchService service = null;

	@GetMapping
	public ResponseEntity<SearchResultDTO> basicSearch(@RequestParam() Optional<String> q) {

		var builder = SearchResultDTO.builder();

		if (service == null) {
			builder.error("internal server error");
			SearchResultDTO resultDTO = builder.build();
			return ResponseEntity.internalServerError().body(resultDTO);
		}

		if (q.isEmpty()) {
			builder.error("parameter cannot be empty");
			SearchResultDTO resultDTO = builder.build();
			return ResponseEntity.badRequest().body(resultDTO);
		}

		List<BasicModel> searchResult = service.searchByCPF(q.get());
		builder.data(new SearchDataDTO(searchResult));
		SearchResultDTO resultDTO = builder.build();

		return ResponseEntity.ok(resultDTO);
	}
}
