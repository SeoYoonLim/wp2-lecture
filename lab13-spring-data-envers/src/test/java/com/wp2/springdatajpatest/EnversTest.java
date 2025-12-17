package com.wp2.springdatajpatest;

import java.util.List;

import org.assertj.core.util.Lists;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.wp2.springdatajpatest.entity.Post;
import com.wp2.springdatajpatest.entity.Reply;
import com.wp2.springdatajpatest.repository.PostService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class EnversTest {

	@Autowired
	private PostService postService;
	
	private Post getPost(String title, String content) {
		return Post.builder()
				.title(title)
				.content(content)
				.build();
	}
	
	private void insertReply(Post post, String content) {
		for (int i=0; i<10; i++) {
			Reply reply = Reply.builder()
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

        Post post = getPost("first post", "this is the first test post.");
        Post secondPost = getPost("second post", "this is the second post.");

        post = postService.save(post);
        secondPost = postService.save(secondPost);

        insertReply(post, "first-reply-");
        insertReply(secondPost, "second-reply-");
	}

	@Test
	public void testEntityAuditing() {
		List<Post> posts = postService.findAll();
		listPostWithReply(posts);
		
		Post post = postService.findById(1L);
		post.setTitle(post.getTitle()+"-modified");
		post.removeReply(9L);
		
		post = postService.save(post);
		
		post = postService.findById(1L);
		listPostWithReply(Lists.list(post));
		
		post = postService.findLatestPostRevisionById(1L);
		listPostWithReply(Lists.list(post));
	}
	
	private void listPostWithReply(List<Post> posts) {
		posts.forEach(post -> {
			log.info(post.toString());
			if (post.getReplies() != null) {
				post.getReplies().forEach(reply -> log.info("\t- " + reply.toString()));
			}
		});
	}
}
