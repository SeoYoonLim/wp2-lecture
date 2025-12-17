package com.wp2.webboard.board.service;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "T_BOARD")
public class ArticleDO {

	@Id
	@Column(name = "ARTICLENO")
	private int articleNO;

	@Column(name = "PARENTNO")
	private int parentNO;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "CONTENT")
	private String content;

	@Column(name = "IMAGEFILENAME")
	private String imageFileName;

	@Column(name = "ID")
	private String id;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "WRITEDATE")
	private Date writeDate;

	// 계층형 게시판 출력 시 사용되는 레벨 정보(테이블 컬럼 아님)
	@jakarta.persistence.Transient
	private int level;
	
	public ArticleDO() {
	}

	public ArticleDO(int articleNO, int parentNO, String title, String content, String imageFileName, String id,
			Date writeDate, int level) {
		super();
		this.articleNO = articleNO;
		this.parentNO = parentNO;
		this.title = title;
		this.content = content;
		this.imageFileName = imageFileName;
		this.id = id;
		this.writeDate = writeDate;
		this.level = level;
	}

	public int getArticleNO() {
		return articleNO;
	}

	public void setArticleNO(int articleNO) {
		this.articleNO = articleNO;
	}

	public int getParentNO() {
		return parentNO;
	}

	public void setParentNO(int parentNO) {
		this.parentNO = parentNO;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getImageFileName() {
		return imageFileName;
	}

	public void setImageFileName(String imageFileName) {
		this.imageFileName = imageFileName;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Date getWriteDate() {
		return writeDate;
	}

	public void setWriteDate(Date writeDate) {
		this.writeDate = writeDate;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	@PrePersist
	protected void onCreate() {
		if (writeDate == null) {
			writeDate = new Date();
		}
	}

	@Override
	public String toString() {
		return "BoardDO [articleNO=" + articleNO + ", parentNO=" + parentNO + ", title=" + title + ", content="
				+ content + ", imageFileName=" + imageFileName + ", id=" + id + ", writeDate=" + writeDate + ", level="
				+ level + "]";
	}
		
}
