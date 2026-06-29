package com.rutuja.careerguide.repository;

import com.rutuja.careerguide.entity.Career;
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
public interface CareerRepository extends JpaRepository<Career, Long>, JpaSpecificationExecutor<Career> {

    // ───────────── Derived Find Methods ─────────────

    Optional<Career> findByCareerName(String careerName);

    List<Career> findByCategory(String category);

    List<Career> findByCareerNameContainingIgnoreCase(String keyword);

    List<Career> findByFutureScopeContainingIgnoreCase(String futureScope);

    List<Career> findByRequiredSkillsContainingIgnoreCase(String skill);

    List<Career> findByAverageSalaryGreaterThanEqual(Double salary);

    List<Career> findByAverageSalaryBetween(Double minSalary, Double maxSalary);

    List<Career> findByCategoryOrderByCareerNameAsc(String category);

    // ───────────── Exists & Count ─────────────

    boolean existsByCareerName(String careerName);

    long countByCategory(String category);

    // ───────────── Pagination ─────────────

    Page<Career> findByCategory(String category, Pageable pageable);

    Page<Career> findByAverageSalaryGreaterThanEqual(Double salary, Pageable pageable);

    // ───────────── JPQL Queries ─────────────

    @Query("SELECT c FROM Career c WHERE LOWER(c.careerName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(c.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Career> searchCareer(@Param("keyword") String keyword);

    @Query("SELECT c FROM Career c WHERE c.averageSalary >= :salary ORDER BY c.averageSalary DESC")
    List<Career> findHighSalaryCareers(@Param("salary") Double salary);

    @Query("SELECT COUNT(c) FROM Career c WHERE c.category = :category")
    long totalCareerByCategory(@Param("category") String category);

    @Query("SELECT AVG(c.averageSalary) FROM Career c")
    Double averageSalary();

    // ───────────── Native SQL ─────────────

    @Query(value = "SELECT * FROM careers WHERE category = :category", nativeQuery = true)
    List<Career> findByCategoryNative(@Param("category") String category);

    @Query(value = "SELECT * FROM careers ORDER BY average_salary DESC LIMIT :limit", nativeQuery = true)
    List<Career> findTopSalaryCareer(@Param("limit") int limit);

    // ───────────── Modifying Queries ─────────────

    @Modifying
    @Transactional
    @Query("UPDATE Career c SET c.averageSalary = :salary WHERE c.id = :id")
    int updateAverageSalary(@Param("id") Long id,
                            @Param("salary") Double salary);

    @Modifying
    @Transactional
    @Query("UPDATE Career c SET c.futureScope = :futureScope WHERE c.id = :id")
    int updateFutureScope(@Param("id") Long id,
                          @Param("futureScope") String futureScope);
}