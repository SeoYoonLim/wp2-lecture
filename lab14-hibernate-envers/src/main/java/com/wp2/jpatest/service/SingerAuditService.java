package com.wp2.jpatest.service;

import java.util.List;

import com.wp2.jpatest.entities.Singer;
import com.wp2.jpatest.entities.SingerAudit;

public interface SingerAuditService {

	List<SingerAudit> findAll();
	SingerAudit findById(Long id);
	SingerAudit save(SingerAudit singer);
	SingerAudit findAuditByRevision(Long id, int revision);

}
