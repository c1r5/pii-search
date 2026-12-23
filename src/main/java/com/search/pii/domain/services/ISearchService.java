package com.search.pii.domain.services;

import java.util.List;
import java.util.Optional;

import com.search.pii.domain.models.BasicModel;

public interface ISearchService {
	public List<BasicModel> search(String term, Optional<String> birthdate);
}
