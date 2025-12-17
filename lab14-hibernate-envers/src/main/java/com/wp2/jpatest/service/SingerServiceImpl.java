package com.wp2.jpatest.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.jpatest.entities.Singer;
import com.wp2.jpatest.entities.Singer_;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Service("singerService")
@Repository
@Transactional
public class SingerServiceImpl implements SingerService {
	
	private static Logger logger = LoggerFactory.getLogger(SingerServiceImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findAll() {
		return em.createNamedQuery(Singer.FIND_ALL, Singer.class)
				   .getResultList();
	}

	@Override
	public List<Singer> findAllWithAlbums() {
		return em.createNamedQuery(Singer.FIND_ALL_WITH_ALBUM, Singer.class)
				   .getResultList();
	}

	@Override
	public List<Singer> findAllByNativeQuery() {
		return null;
	}

	@Override
	public Singer findById(Long id) {
		TypedQuery<Singer> query = em.createNamedQuery(Singer.FIND_SINGER_BY_ID, Singer.class);
		query.setParameter("id", id);
		return query.getSingleResult();
	}

	@Override
	public Singer save(Singer singer) {
		em.persist(singer);
		return singer;
	}

	@Override
	public Singer update(Singer singer) {
		return em.merge(singer);
	}

	@Override
	public void delete(Singer singer) {
		Singer mergedContact = em.merge(singer);
		em.remove(mergedContact);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findByCriteriaQuery(String firstName, String lastName) {
		logger.info("성이 " + lastName + "이고 이름이 " + firstName + "인 가수 검색");
		
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<Singer> criteriaQuery = cb.createQuery(Singer.class);
		
		Root<Singer> singerRoot = criteriaQuery.from(Singer.class);
		singerRoot.fetch(Singer_.albums, JoinType.LEFT);
		singerRoot.fetch(Singer_.instruments, JoinType.LEFT);
		
		criteriaQuery.select(singerRoot).distinct(true);
		
		Predicate criteria = cb.conjunction();
		
		if (firstName != null) {
			Predicate p = cb.equal(singerRoot.get(Singer_.firstName), firstName);
			criteria = cb.and(criteria, p);
		}
		if (lastName != null) {
			Predicate p = cb.equal(singerRoot.get(Singer_.lastName), lastName);
			criteria = cb.and(criteria, p);
		}
		
		criteriaQuery.where(criteria);
		
		return em.createQuery(criteriaQuery).getResultList();		
	}

}
