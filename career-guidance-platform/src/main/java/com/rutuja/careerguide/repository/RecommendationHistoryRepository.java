package com.rutuja.careerguide.repository;

import com.rutuja.careerguide.entity.RecommendationHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RecommendationHistoryRepository extends JpaRepository<RecommendationHistory, Long>,
        JpaSpecificationExecutor<RecommendationHistory> {

    // ───────────── Derived Find Methods ─────────────

    List<RecommendationHistory> findByUser_Id(Long userId);

    List<RecommendationHistory> findByRecommendedCareer(String recommendedCareer);

    List<RecommendationHistory> findByRecommendedCareerContainingIgnoreCase(String keyword);

    List<RecommendationHistory> findByRecommendationDateAfter(LocalDateTime date);

    List<RecommendationHistory> findByRecommendationDateBetween(
            LocalDateTime start,
            LocalDateTime end);

    List<RecommendationHistory> findByUser_IdOrderByRecommendationDateDesc(Long userId);

    RecommendationHistory findTopByUser_IdOrderByRecommendationDateDesc(Long userId);

    // ───────────── Exists & Count ─────────────

    long countByRecommendedCareer(String career);

    long countByUser_Id(Long userId);

    // ───────────── Pagination ─────────────

    Page<RecommendationHistory> findByUser_Id(Long userId, Pageable pageable);

    Page<RecommendationHistory> findByRecommendedCareer(
            String career,
            Pageable pageable);

    // ───────────── JPQL Queries ─────────────

    @Query("""
            SELECT r
            FROM RecommendationHistory r
            WHERE LOWER(r.recommendedCareer)
            LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<RecommendationHistory> searchCareerHistory(
            @Param("keyword") String keyword);

    @Query("""
            SELECT COUNT(r)
            FROM RecommendationHistory r
            WHERE r.user.id=:userId
            """)
    long totalRecommendationsByUser(
            @Param("userId") Long userId);

    @Query("""
            SELECT r
            FROM RecommendationHistory r
            ORDER BY r.recommendationDate DESC
            """)
    List<RecommendationHistory> latestRecommendations();

    // ───────────── Native SQL ─────────────

    @Query(value = """
            SELECT *
            FROM recommendation_history
            WHERE recommended_career=:career
            """,
            nativeQuery = true)
    List<RecommendationHistory> findCareerNative(
            @Param("career") String career);

    @Query(value = """
            SELECT *
            FROM recommendation_history
            ORDER BY recommendation_date DESC
            LIMIT :limit
            """,
            nativeQuery = true)
    List<RecommendationHistory> latestHistory(
            @Param("limit") int limit);

    // ───────────── Modifying Queries ─────────────

    @Modifying
    @Transactional
    @Query("""
            UPDATE RecommendationHistory r
            SET r.recommendedCareer=:career
            WHERE r.id=:id
            """)
    int updateRecommendedCareer(
            @Param("id") Long id,
            @Param("career") String career);

}