package com.rutuja.careerguide.repository;

import com.rutuja.careerguide.entity.QuizResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizResultRepository extends JpaRepository<QuizResult, Long>, JpaSpecificationExecutor<QuizResult> {

    // ───────────── Derived Find Methods ─────────────

    List<QuizResult> findByUser_Id(Long userId);

    List<QuizResult> findByStudentNameContainingIgnoreCase(String studentName);

    List<QuizResult> findByRecommendedCareer(String career);

    List<QuizResult> findByRecommendedCareerContainingIgnoreCase(String career);

    List<QuizResult> findByAptitudeScoreGreaterThanEqual(Integer score);

    List<QuizResult> findByLogicalScoreGreaterThanEqual(Integer score);

    List<QuizResult> findByManagementScoreGreaterThanEqual(Integer score);

    List<QuizResult> findByCreativityScoreGreaterThanEqual(Integer score);

    Optional<QuizResult> findTopByUser_IdOrderByIdDesc(Long userId);

    // ───────────── Exists & Count ─────────────

    boolean existsByStudentName(String studentName);

    long countByRecommendedCareer(String career);

    long countByUser_Id(Long userId);

    // ───────────── Pagination ─────────────

    Page<QuizResult> findByRecommendedCareer(String career, Pageable pageable);

    Page<QuizResult> findByUser_Id(Long userId, Pageable pageable);

    // ───────────── JPQL Queries ─────────────

    @Query("""
            SELECT q
            FROM QuizResult q
            WHERE LOWER(q.studentName)
            LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(q.recommendedCareer)
            LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<QuizResult> searchQuizResults(@Param("keyword") String keyword);

    @Query("""
            SELECT AVG(q.aptitudeScore)
            FROM QuizResult q
            """)
    Double averageAptitudeScore();

    @Query("""
            SELECT AVG(q.logicalScore)
            FROM QuizResult q
            """)
    Double averageLogicalScore();

    @Query("""
            SELECT AVG(q.creativityScore)
            FROM QuizResult q
            """)
    Double averageCreativityScore();

    @Query("""
            SELECT AVG(q.managementScore)
            FROM QuizResult q
            """)
    Double averageManagementScore();

    // ───────────── Native SQL ─────────────

    @Query(value = "SELECT * FROM quiz_results WHERE recommended_career = :career",
            nativeQuery = true)
    List<QuizResult> findByCareerNative(@Param("career") String career);

    @Query(value = """
            SELECT *
            FROM quiz_results
            ORDER BY aptitude_score DESC
            LIMIT :limit
            """,
            nativeQuery = true)
    List<QuizResult> topAptitudeStudents(@Param("limit") int limit);

    // ───────────── Modifying Queries ─────────────

    @Modifying
    @Transactional
    @Query("""
            UPDATE QuizResult q
            SET q.recommendedCareer=:career
            WHERE q.id=:id
            """)
    int updateRecommendedCareer(
            @Param("id") Long id,
            @Param("career") String career);

}