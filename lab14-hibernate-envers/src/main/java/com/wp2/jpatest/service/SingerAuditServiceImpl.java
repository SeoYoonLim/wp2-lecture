package com.wp2.jpatest.service;

import java.util.List;
import java.util.Optional;

import org.hibernate.envers.AuditReader;
import org.hibernate.envers.AuditReaderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.google.common.collect.Lists;
import com.wp2.jpatest.entities.SingerAudit;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service("singerAuditService")
@Transactional
public class SingerAuditServiceImpl implements SingerAuditService {

	@Autowired
	private SingerAuditRepository singerRepository;
	
	@PersistenceContext
	private EntityManager entityManager;

	@Transactional(readOnly = true)
	@Override
	public List<SingerAudit> findAll() {
		return Lists.newArrayList(singerRepository.findAll());
	}

	@Transactional(readOnly = true)
	@Override
	public SingerAudit findById(Long id) {
		Optional<SingerAudit> result = singerRepository.findById(id);
		return result.orElse(null);
	}

	@Override
	public SingerAudit save(SingerAudit singer) {
		return singerRepository.save(singer);
	}

	@Transactional(readOnly = true)
	@Override
	public SingerAudit findAuditByRevision(Long id, int revision) {
		AuditReader auditReader = AuditReaderFactory.get(entityManager);
//		System.out.println(">>> Revision list: " + auditReader.getRevisions(SingerAudit.class, id));
		return auditReader.find(SingerAudit.class, id, revision);
	}

}
