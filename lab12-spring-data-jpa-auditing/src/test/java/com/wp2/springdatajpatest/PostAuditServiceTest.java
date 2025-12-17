package com.wp2.springdatajpatest;

import java.util.List;

import org.assertj.core.util.Lists;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.wp2.springdatajpatest.entity.PostAudit;
import com.wp2.springdatajpatest.entity.ReplyAudit;
import com.wp2.springdatajpatest.repository.PostAuditService;

import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@EnableJpaAuditing
public class PostAuditServiceTest {

	@Autowired
	private EntityManager em;
	
	@Autowired
	private PostAuditService postService;
	
	private PostAudit getPost(String title, String content) {
		return PostAudit.builder()
				.title(title)
				.content(content)
				.build();
	}
	
	private void insertReply(PostAudit post, String content) {
		for (int i=0; i<10; i++) {
			ReplyAudit reply = ReplyAudit.builder()
							.content(content+i)
							.post(post)
							.build();
			post.addReply(reply);
		}
		log.info(">>> updating a post");
		postService.update(post);
	}
	
	@BeforeEach
	public void setup() {

        PostAudit post = getPost("first post", "this is the first test post.");
        PostAudit secondPost = getPost("second post", "this is the second post.");

        post = postService.save(post);
        secondPost = postService.save(secondPost);

        insertReply(post, "first-reply-");
        insertReply(secondPost, "second-reply-");
        
//        em.flush();
//        em.clear();
	}

	@Test
	public void testEntityAuditing() {
		List<PostAudit> posts = postService.findAll();
		listPostWithReply(posts);
		
		PostAudit post = postService.findById(1L);
		post.setTitle(post.getTitle()+"-modified");
		post.removeReply(9L);
		
		post = postService.save(post);
		
		post = postService.findById(1L);
		listPostWithReply(Lists.list(post));		
	}

//	@Test
//	public void testFindByTitleConatins() {
//		log.info("Execute testFindByTitleConatins()...");
//		List<Post> posts = postRepository.findByTitleContains("post");
//		listPostWithReply(posts);		
//	}
	
//	@Test
//	public void testFindByTitleConatinsFetchJoin() {
//		log.info("Execute testFindByTitleConatinsFetchJoin()...");
//		List<Post> posts = postRepository.findDistinctByTitleContainsFetchJoin("post");
//		listPostWithReply(posts);		
//	}
	
//	@Test
//	public void testFindByTitleConatinsEntyGraph() {
//		log.info("Execute testFindByTitleConatinsEntyGraph()...");
//		List<Post> posts = postRepository.findDistinctByTitleContainsEntityGraph("post");
//		listPostWithReply(posts);		
//	}
	
//	@Test
//	public void testFindByTitleOrContentSpecification() {
//		log.info("Execute testFindByTitleOrContentSpecification()...");
//		List<Post> posts = postRepository.findByTitleOrContentSpecification("test");
//		listPostWithReply(posts);		
//	}
	
	private void listPostWithReply(List<PostAudit> posts) {
		posts.forEach(post -> {
			log.info(post.toString());
			if (post.getReplies() != null) {
				post.getReplies().forEach(reply -> log.info("\t- " + reply.toString()));
			}
		});
	}
}
