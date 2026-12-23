package com.search.pii.search;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.search.pii.domain.models.BasicModel;
import com.search.pii.domain.repositories.ISearchRepository;
import com.search.pii.domain.services.ISearchService;

@Service
public class SearchService implements ISearchService {
	@Autowired
	private final ISearchRepository repository = null;

	@Override
	public List<BasicModel> search(String term, Optional<String> birthdate) {
		// TODO Auto-generated method stub
		return null;
	}
}
