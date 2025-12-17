package com.wp2.springdatajpatest.repository;

import java.util.List;

import com.wp2.springdatajpatest.entity.Post;

public interface PostService {
	
	List<Post> findAll();
	Post findById(Long id);
	Post save(Post post);
	Post update(Post post);
	
	Post findLatestPostRevisionById(Long id);
	
}
