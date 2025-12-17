package com.wp2.springdatajpatest.repository;

import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;

@Service
@Repository
@Transactional
@Slf4j
public class SingerSummaryUntypeImpl {
	
	@PersistenceContext
	private EntityManager em;
	
	@Transactional(readOnly = true)
	public void displayAllSingerSummary() {
		String jpql = 
			"select s.firstName, s.lastName, a.title from Singer s " +
			"left join s.albums a " +
			"where a.releaseDate = (select max(a2.releaseDate) " +
			"from Album a2 where a2.singer.id = s.id)";

		List result = em.createQuery(jpql).getResultList();
		int count = 0;
		
		log.info("--- Singer Summary: ");
		for (Iterator i = result.iterator();i.hasNext();) {
			Object[] values = (Object[])i.next();
			log.info(++count + ": " + values[0] + ", " + values[1] + ", " + values[2]);
		}
	}
}
