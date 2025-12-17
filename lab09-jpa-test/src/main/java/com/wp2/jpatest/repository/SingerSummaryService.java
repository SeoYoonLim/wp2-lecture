package com.wp2.jpatest.repository;

import java.util.List;

import com.wp2.jpatest.view.SingerSummary;

public interface SingerSummaryService {

	public List<SingerSummary> findAll(); 
	
}
