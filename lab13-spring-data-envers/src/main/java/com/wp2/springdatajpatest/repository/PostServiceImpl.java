package com.wp2.springdatajpatest.repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.history.Revision;
import org.springframework.data.repository.history.RevisionRepository;
import org.springframework.stereotype.Service;

import com.wp2.springdatajpatest.entity.Post;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PostServiceImpl implements PostService {
	
	private final PostRepository postRepository;

	public PostServiceImpl(PostRepository postRepository) {
		this.postRepository = postRepository;
	}

	@Override
	public List<Post> findAll() {
		return postRepository.findAllWithReplies();
	}

	@Override
	public Post findById(Long id) {
		return postRepository.findByIdWithReplies(id);
	}

	@Override
	public Post save(Post post) {
		return postRepository.save(post);
	}

	@Override
	public Post update(Post post) {
		return postRepository.save(post);
	}

	@Override
	public Post findLatestPostRevisionById(Long id) {
		Revision<Long, Post> latestRevision = postRepository.findRevisions(id).getLatestRevision();
//		postRepository.findRevisions(id).getContent().forEach(
//			revision -> log.info(">>> rev=" + revision.getRevisionNumber() + ", entity=" + revision.getEntity()));
		
		Post post = latestRevision.getEntity();
		
		Optional<Long> revisionNumber = latestRevision.getRevisionNumber();
		Optional<Instant> revisionInstant = latestRevision.getRevisionInstant();
		
//		log.info(">>> Revision Info.: rev=" + revisionNumber.get() + ", ts=" + revisionInstant.toString());
		
		return post;
	}

}
