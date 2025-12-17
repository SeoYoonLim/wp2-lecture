package com.wp2.webboard.board.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.wp2.webboard.board.service.ArticleDO;
import com.wp2.webboard.board.service.BoardPagingParams;

//@Mapper
public interface BoardMapper {

	@Insert({"INSERT INTO t_board(articleNO, parentNO, title, content, imageFileName, id)",
		" VALUES(#{articleNO}, #{parentNO}, #{title}, #{content}, #{imageFileName}, #{id})"})
	public int insertArticle(ArticleDO article) throws Exception;
	
	@Update({"<script>"
			+ "UPDATE t_board SET title=#{title}, content=#{content}"
			+ "<if test=\"imageFileName != null\">"
			+ "	  , imageFileName=#{imageFileName}"
			+ "</if>"
			+ "	WHERE articleNO=#{articleNO}"
			+ "</script>"})
	public int updateArticle(ArticleDO article) throws Exception;

	@Delete({"DELETE FROM t_board WHERE articleNO=#{articleNO}"})
	public int deleteArticle(ArticleDO article) throws Exception;
	
	@Delete({
		"DELETE FROM t_board WHERE articleNO IN ("
		+ "	  WITH RECURSIVE Hierarchy (articleNO, parentNO, level) AS ("
		+ "		SELECT t.articleNO, t.parentNO, 1 AS level"
		+ "		FROM t_board t WHERE t.articleNO = #{articleNO}"
		+ "		UNION ALL"
		+ "		SELECT t.articleNO, t.parentNO, h.level + 1 AS level"
		+ "		FROM t_board t"
		+ "		INNER JOIN Hierarchy h ON t.parentNO = h.articleNO"
		+ "	  )"
		+ "	  SELECT articleNO FROM Hierarchy ORDER BY articleNO"
		+ ")"})
	public int deleteArticleHierarchy(ArticleDO article) throws Exception;
	
	@Select({
		"WITH RECURSIVE Hierarchy (articleNO, parentNO, title, content, imageFileName, writeDate, id, level, sort_path) AS ("
		+ "  SELECT t.*, 1 AS level, t.articleNO AS sort_path"
		+ "	 FROM t_board t WHERE t.parentNO = 0"
		+ "	 UNION ALL"
		+ "	 SELECT t.*, h.level + 1 AS level, (h.sort_path - 0.1) AS sort_path"
		+ "	 FROM t_board t\r\n"
		+ "	 INNER JOIN Hierarchy h ON t.parentNO = h.articleNO"
		+ ") "
		+ "SELECT articleNO, parentNO, title, content, imageFileName, writeDate, id, level "
		+ "FROM Hierarchy "
		+ "ORDER BY sort_path DESC "
		+ "LIMIT #{limit} OFFSET #{offset}"})
	public List<ArticleDO> selectArticles(BoardPagingParams boardPagingParam) throws Exception;
	
	@Select({"SELECT * from t_board WHERE articleNO = #{articleNO}"})
	public ArticleDO selectArticle(ArticleDO article) throws Exception;
	
	@Select({
		"WITH RECURSIVE Hierarchy (articleNO, parentNO, level) AS ("
		+ "  SELECT t.articleNO, t.parentNO, 1 AS level"
		+ "  FROM t_board t WHERE t.articleNO = #{articleNO}"
		+ "  UNION ALL"
		+ "  SELECT t.articleNO, t.parentNO, h.level + 1 AS level"
		+ "  FROM t_board t"
		+ "  INNER JOIN Hierarchy h ON t.parentNO = h.articleNO"
		+ ") "
		+ "SELECT articleNO FROM Hierarchy ORDER BY articleNO"})
	public List<Integer> selectArticleHierarchy(ArticleDO article) throws Exception;
	
	@Select({"SELECT MAX(articleNO)+1 FROM t_board"})
	public int getNewArticleNO() throws Exception;
	
	@Select({"SELECT COUNT(articleNO) FROM t_board"})
	public int getTotalArticles() throws Exception;
	
}
