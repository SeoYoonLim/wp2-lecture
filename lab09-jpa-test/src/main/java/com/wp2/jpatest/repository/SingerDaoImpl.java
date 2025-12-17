package com.wp2.jpatest.repository;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.jpatest.entities.Singer;
import com.wp2.jpatest.entities.Singer_;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.extern.slf4j.Slf4j;

@Repository
@Transactional
@Slf4j
public class SingerDaoImpl implements SingerDao {
	
	@PersistenceContext
	private EntityManager em;
	
	@Transactional(readOnly = true)
	@Override
	public List<Singer> findAll() {
		return em.createNamedQuery(Singer.FIND_ALL, Singer.class)
				 .getResultList();
	}

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findAllByNativeQuery() {
//		String FIND_ALL_BY_NATIVE_QUERY = 
//			"SELECT id, first_name, last_name, birth_date, version FROM singer";
//		return em.createNativeQuery(FIND_ALL_BY_NATIVE_QUERY, Singer.class)
//				 .getResultList();
		return em.createNamedQuery(Singer.FIND_ALL_BY_NATIVE_QUERY)
				 .getResultList();
	}

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findAllWithAlbum() {
		return em.createNamedQuery(Singer.FIND_ALL_WITH_ALBUM, Singer.class)
				 .getResultList();
	}

	@Transactional(readOnly = true)
	@Override
	public Singer findById(long id) {
		return em.createNamedQuery(Singer.FIND_BY_ID, Singer.class)
				.setParameter("id", id)
				.getSingleResult();
	}
	
	@Override
	public Singer save(Singer singer) {
		em.persist(singer);
		log.info("Singer 레코드 등록. id: " + singer.getId());
		return singer;
	}

	@Override
	public Singer update(Singer singer) {
		singer = em.merge(singer);
		log.info("Singer 레코드 수정. id: " + singer.getId()
				+ ", version: " + singer.getVersion());
		return singer;
	}

	@Override
	public void delete(Singer singer) {
		Singer managedSinger = em.merge(singer);
		em.remove(managedSinger);
		log.info("Singer 레코드 삭제. id: " + managedSinger.getId());
	}

	@Override
	public List<Singer> findAllByCriteriaQuery(String firstName, String lastName) {
		log.info("성이 " + lastName + "이고 이름이 " + firstName + "인 가수 검색");
		
		// 1. CriteriaBuilder 인스턴스를 생성
		CriteriaBuilder cb = em.getCriteriaBuilder();
		
		// 2. Singer 엔티티 타입의 CriteriaQuery 인스턴스를 생성
		CriteriaQuery<Singer> criteriaQuery = cb.createQuery(Singer.class);
		
		// 3. 데이터를 조회하는 CriteriaQuery의 Root를 지정(from 절에 해당)
		Root<Singer> singerRoot = criteriaQuery.from(Singer.class);
		singerRoot.fetch(Singer_7.albums, JoinType.LEFT);
		singerRoot.fetch(Singer_.instruments, JoinType.LEFT);
		
		// 4. Root를 기준으로 전체 데이터를 조회(select 절에 해당)
		criteriaQuery.select(singerRoot).distinct(true);
		
		// 5. 검색 조건을 생성(where 절에 해당)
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
		
		// 6. CriteriaQuery를 실행하고 결과를 Singer 엔티티로 맵핑
		return em.createQuery(criteriaQuery).getResultList();
	}

}
