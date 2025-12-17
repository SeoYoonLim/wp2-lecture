package com.wp2.springdatajpatest.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(exclude = {"replies"}, callSuper = true)
public class PostAudit extends AuditableEntity<PostAudit>{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column
	private String title;
	
	@Column
	private String content;

	@OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<ReplyAudit> replies;
	
	public void addReply(ReplyAudit reply) {
		if (replies == null) {
			replies = new ArrayList<ReplyAudit>();
		}
		replies.add(reply);
	}
	
	public void removeReply(Long id) {
		if (replies != null) {
			replies.removeIf(r -> r.getId() == id);
		}
	}
	
	@Version
	@Column(name = "VERSION")
	private int version;
	
}
