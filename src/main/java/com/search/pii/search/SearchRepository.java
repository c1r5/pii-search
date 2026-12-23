package com.search.pii.search;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.search.pii.domain.models.BasicModel;
import com.search.pii.domain.repositories.ISearchRepository;

@Repository
public class SearchRepository implements ISearchRepository {
	@Override
	public List<BasicModel> search(String term, String kind) {
		return null;

	}
}
