package com.deepak.kiddo.repo;

import com.deepak.kiddo.entity.Customers;
import com.deepak.kiddo.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo extends JpaRepository<Customers,Integer> {
    boolean existsByEmail(String email);
    Customers findByEmail(String email);
    boolean existsByFullName(String FullName);
    Page<Customers> findAll(Pageable pageable);

    @Query("""
            SELECT u FROM Customers u
            WHERE (:keyword IS NULL OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')))
               OR (:keyword IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%')))
               OR (:keyword IS NULL OR LOWER(u.password) LIKE LOWER(CONCAT('%', :keyword, '%')))
        """)
    Page<Customers> searchUsers(String keyword, Pageable pageable);


}

