package com.wp2.springdatajpatest.repository;

import java.util.List;

import com.wp2.springdatajpatest.entity.PostAudit;

public interface PostAuditService {

	List<PostAudit> findAll();
	PostAudit findById(Long id);
	PostAudit save(PostAudit post);
	PostAudit update(PostAudit post);
	
}
