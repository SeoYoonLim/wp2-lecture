package com.wp2.hibernatetest.repository;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.hibernatetest.entities.Album;
import com.wp2.hibernatetest.entities.Singer;

import lombok.extern.slf4j.Slf4j;

@Repository
@Transactional
@Slf4j
public class SingerDaoImpl implements SingerDao {
	
	private SessionFactory sessionFactory;
	
	public SingerDaoImpl(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findAll() {
		String hql = "select s from Singer s";
		return sessionFactory.getCurrentSession().createQuery(hql, Singer.class).list();
	}

	@Transactional(readOnly = true)
	@Override
	public List<Singer> findAllWithAlbum() {
		return sessionFactory.getCurrentSession()
				.createNamedQuery("Singer.findAllWithAlbum", Singer.class)
				.list();
	}

	@Transactional(readOnly = true)
	@Override
	public Singer findById(long id) {
		return sessionFactory.getCurrentSession()
				.createNamedQuery("Singer.findById", Singer.class)
				.setParameter("id", id)
				.uniqueResult();
	}

	@Override
	public Singer save(Singer singer) {
		sessionFactory.getCurrentSession().persist(singer);
		log.info("Singer 레코드 등록. id: " + singer.getId());
		return singer;
	}

	@Override
	public Singer update(Singer singer) {
		singer = sessionFactory.getCurrentSession().merge(singer);
		log.info("Singer 레코드 수정. id: " + singer.getId()
				+ ", version: " + singer.getVersion());
		return singer;
	}

	@Override
	public void delete(Singer singer) {
		sessionFactory.getCurrentSession().remove(singer);
		log.info("Singer 레코드 삭제. id: " + singer.getId());
	}

}
