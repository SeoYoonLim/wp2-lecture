package com.wp2.jpatest.service;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.jpatest.view.SingerSummary;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service("singerSummaryService")
@Repository
@Transactional
public class SingerSummaryServiceImpl implements SingerSummaryService {

	@PersistenceContext
	private EntityManager em;
	
	@Transactional(readOnly = true)
	@Override
	public List<SingerSummary> findAll() {
		List<SingerSummary> result = em.createQuery(
				"select new com.wp2.jpatest.view.SingerSummary(s.firstName, s.lastName, a.title) from Singer s " +
				"left join s.albums a " +
				"where a.releaseDate=(select max(a2.releaseDate) " +
				"from Album a2 where a2.singer.id=s.id)",
			SingerSummary.class).getResultList();
		return result;
	}

}
