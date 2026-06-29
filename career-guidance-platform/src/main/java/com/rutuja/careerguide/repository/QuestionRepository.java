package com.rutuja.careerguide.repository;

import com.rutuja.careerguide.entity.Question;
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
public interface QuestionRepository extends JpaRepository<Question, Long>, JpaSpecificationExecutor<Question> {

    // ───────────── Derived Find Methods ─────────────

    List<Question> findByCategory(String category);

    List<Question> findByCategoryOrderByIdAsc(String category);

    List<Question> findByQuestionTextContainingIgnoreCase(String keyword);

    Optional<Question> findByQuestionText(String questionText);

    List<Question> findByCorrectAnswer(String correctAnswer);

    // ───────────── Exists & Count ─────────────

    boolean existsByQuestionText(String questionText);

    long countByCategory(String category);

    // ───────────── Pagination ─────────────

    Page<Question> findByCategory(String category, Pageable pageable);

    // ───────────── JPQL Queries ─────────────

    @Query("SELECT q FROM Question q WHERE LOWER(q.questionText) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Question> searchQuestion(@Param("keyword") String keyword);

    @Query("SELECT q FROM Question q WHERE q.category = :category ORDER BY q.id ASC")
    List<Question> findQuestionsByCategory(@Param("category") String category);

    @Query("SELECT COUNT(q) FROM Question q WHERE q.category = :category")
    long totalQuestionsByCategory(@Param("category") String category);

    // ───────────── Native SQL ─────────────

    @Query(value = "SELECT * FROM questions WHERE category = :category", nativeQuery = true)
    List<Question> findByCategoryNative(@Param("category") String category);

    @Query(value = "SELECT * FROM questions ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<Question> findRandomQuestions(@Param("limit") int limit);

    // ───────────── Modifying Queries ─────────────

    @Modifying
    @Transactional
    @Query("UPDATE Question q SET q.correctAnswer = :answer WHERE q.id = :id")
    int updateCorrectAnswer(@Param("id") Long id,
                            @Param("answer") String answer);

    @Modifying
    @Transactional
    @Query("UPDATE Question q SET q.category = :category WHERE q.id = :id")
    int updateCategory(@Param("id") Long id,
                       @Param("category") String category);

}