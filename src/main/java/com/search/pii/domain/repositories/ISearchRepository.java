package com.search.pii.domain.repositories;

import java.util.List;

import com.search.pii.domain.models.BasicModel;

public interface ISearchRepository {
	List<BasicModel> search(String term, String kind);
}
