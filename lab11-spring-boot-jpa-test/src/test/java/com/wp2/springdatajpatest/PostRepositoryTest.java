package com.wp2.springdatajpatest;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.wp2.springdatajpatest.entity.Post;
import com.wp2.springdatajpatest.entity.Reply;
import com.wp2.springdatajpatest.repository.PostRepository;

import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@DataJpaTest
public class PostRepositoryTest {

	@Autowired
	private EntityManager em;
	
	@Autowired
	private PostRepository postRepository;
	
	private Post getPost(String title, String content) {
		return Post.builder()
				.title(title)
				.content(content)
				.build();
	}
	
	private void insertReply(Post post, String content) {
		for (int i=0; i<10; i++) {
			Reply reply = Reply.builder()
							.content(content)
							.post(post)
							.build();
			post.addReply(reply);
		}
	}
	
	@BeforeEach
	public void setup() {

        Post post = getPost("first post", "this is the first test post.");
        Post secondPost = getPost("second post", "this is the second post.");

        postRepository.save(post);
        postRepository.save(secondPost);

        insertReply(post, "first-reply-");
        insertReply(secondPost, "second-reply-");
        
        em.flush();
        em.clear();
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
	
	@Test
	public void testFindByTitleOrContentSpecification() {
		log.info("Execute testFindByTitleOrContentSpecification()...");
		List<Post> posts = postRepository.findByTitleOrContentSpecification("test");
		listPostWithReply(posts);		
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
