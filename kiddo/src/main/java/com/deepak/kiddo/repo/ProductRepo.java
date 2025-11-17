package com.deepak.kiddo.repo;

import com.deepak.kiddo.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
    boolean existsByEmail(String email);
    Product findByEmail(String email);
    boolean existsByFirstName(String FirstName);
    Page<Product> findAll(Pageable pageable);

    @Query("""
            SELECT u FROM Product u
            WHERE (:keyword IS NULL OR LOWER(u.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')))
               OR (:keyword IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%')))
               OR (:keyword IS NULL OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')))
        """)
    Page<Product> searchUsers(String keyword, Pageable pageable);

}

