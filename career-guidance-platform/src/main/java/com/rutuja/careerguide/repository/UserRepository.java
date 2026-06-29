package com.rutuja.careerguide.repository;

import com.rutuja.careerguide.entity.Role;
import com.rutuja.careerguide.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    // ───────────── Derived Find Methods ─────────────

    Optional<User> findByEmail(String email);

    List<User> findByRole(Role role);

    List<User> findByFullNameContainingIgnoreCase(String fullName);

    List<User> findByActive(Boolean active);

    List<User> findByRegistrationDateAfter(LocalDate date);

    List<User> findByRegistrationDateBetween(LocalDate start, LocalDate end);

    List<User> findByRoleAndActive(Role role, Boolean active);

    List<User> findByRoleOrderByFullNameAsc(Role role);

    // ───────────── Exists & Count ─────────────

    boolean existsByEmail(String email);

    long countByRole(Role role);

    long countByActive(Boolean active);

    // ───────────── Pagination ─────────────

    Page<User> findByRole(Role role, Pageable pageable);

    Page<User> findByActive(Boolean active, Pageable pageable);

    // ───────────── JPQL Queries ─────────────

    @Query("SELECT u FROM User u WHERE LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<User> searchUsers(@Param("keyword") String keyword);

    @Query("SELECT u FROM User u WHERE u.registrationDate >= :date")
    List<User> findRegisteredAfter(@Param("date") LocalDate date);

    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role")
    long totalUsersByRole(@Param("role") Role role);

    // ───────────── Native SQL ─────────────

    @Query(value = "SELECT * FROM users WHERE email = :email", nativeQuery = true)
    Optional<User> findByEmailNative(@Param("email") String email);

    @Query(value = "SELECT * FROM users WHERE active = true", nativeQuery = true)
    List<User> findAllActiveUsersNative();

    // ───────────── Modifying Queries ─────────────

    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.active = :status WHERE u.id = :id")
    int updateUserStatus(@Param("id") Long id,
                         @Param("status") Boolean status);

}