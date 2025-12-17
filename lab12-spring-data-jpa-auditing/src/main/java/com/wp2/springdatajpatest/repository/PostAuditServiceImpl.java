package com.wp2.springdatajpatest.repository;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wp2.springdatajpatest.entity.PostAudit;

@Service
@Transactional
public class PostAuditServiceImpl implements PostAuditService {

	private final PostAuditRepository postRepository;
	
	public PostAuditServiceImpl(PostAuditRepository postRepository) {
		this.postRepository = postRepository;
	}

	@Transactional(readOnly = true)
	@Override
	public List<PostAudit> findAll() {
		return postRepository.findAllWithReplies();
	}

	@Transactional(readOnly = true)
	@Override
	public PostAudit findById(Long id) {
//		return postRepository.findById(id).get();
		return postRepository.findByIdWithReplies(id);
	}

	@Override
	public PostAudit save(PostAudit post) {
		return postRepository.save(post);
	}

	@Override
	public PostAudit update(PostAudit post) {
		return postRepository.save(post);
	}

}
