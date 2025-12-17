package com.wp2.grademanagement.repository;

import com.wp2.grademanagement.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
	List<Grade> findByStudentId(Long studentId);
	Optional<Grade> findByStudentIdAndCourseId(Long studentId, Long courseId);
	boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
	
	@Query("SELECT g FROM Grade g JOIN FETCH g.student JOIN FETCH g.course WHERE g.student.id = :studentId")
	List<Grade> findByStudentIdWithDetails(@Param("studentId") Long studentId);
}

