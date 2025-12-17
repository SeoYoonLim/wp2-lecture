package com.wp2.springdatajpatest.repository;

import java.util.List;

import com.wp2.springdatajpatest.view.SingerSummary;

public interface SingerSummaryService {

	public List<SingerSummary> findAll(); 
	
}
