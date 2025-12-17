package com.wp2.springdatajpatest.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.domain.Specification;

import com.wp2.springdatajpatest.entity.Post;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class PostSpecification {

	public static Specification<Post> likeTitle(String title) {
		return new Specification<Post>() {
			@Override
			public Predicate toPredicate(Root<Post> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
				return criteriaBuilder.like(root.get("title"), "%"+title+"%");
			}
		};	
	}
	
	public static Specification<Post> likeContent(String content) {
		return (root, query, criteriaBuilder) -> {
			return criteriaBuilder.like(root.get("content"), "%"+content+"%");
		};
	}
	
}
