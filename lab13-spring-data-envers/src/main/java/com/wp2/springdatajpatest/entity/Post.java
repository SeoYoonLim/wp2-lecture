package com.wp2.springdatajpatest.entity;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Audited
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(exclude = {"replies"})
public class Post {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Audited(withModifiedFlag = true, modifiedColumnName = "titleChanged")
	@Column
	private String title;
	
	@Column
	private String content;

	@NotAudited
	@OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Reply> replies;
	
	public void addReply(Reply reply) {
		if (replies == null) {
			replies = new ArrayList<Reply>();
		}
		replies.add(reply);
	}
	
	public void removeReply(Long id) {
		if (replies != null) {
			replies.removeIf(r -> r.getId() == id);
		}
	}
	
}
