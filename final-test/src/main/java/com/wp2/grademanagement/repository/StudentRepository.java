package com.wp2.grademanagement.repository;

import com.wp2.grademanagement.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	Optional<Student> findByStudentNumber(String studentNumber);
	@Query("SELECT s FROM Student s WHERE s.user.id = :userId")
	Optional<Student> findByUserId(@Param("userId") Long userId);
	boolean existsByStudentNumber(String studentNumber);
	
	@Query("SELECT s FROM Student s LEFT JOIN FETCH s.grades g LEFT JOIN FETCH g.course ORDER BY s.studentNumber")
	List<Student> findAllWithGrades();
	
	// 검색 기능을 포함한 쿼리
	@Query("SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.grades g LEFT JOIN FETCH g.course " +
		   "WHERE (:keyword IS NULL OR :keyword = '' OR " +
		   "LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		   "LOWER(s.studentNumber) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
		   "ORDER BY s.studentNumber")
	List<Student> findAllWithGradesByKeyword(@Param("keyword") String keyword);
	
	// 페이지네이션을 위한 카운트 쿼리
	@Query("SELECT COUNT(DISTINCT s) FROM Student s " +
		   "WHERE (:keyword IS NULL OR :keyword = '' OR " +
		   "LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		   "LOWER(s.studentNumber) LIKE LOWER(CONCAT('%', :keyword, '%')))")
	long countByKeyword(@Param("keyword") String keyword);
}

