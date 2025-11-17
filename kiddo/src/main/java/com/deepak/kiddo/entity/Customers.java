package com.deepak.kiddo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Where;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@Table(name="customers")
@Where(clause="is_deleted=false")

public class Customers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;
    @Column(nullable=false, name="full_name")
    private String fullName;
    @Column(nullable=false,unique = true, name="email")
    private String email;
    @Column(nullable=false,unique = true, name="phone_number")
    private String phoneNumber;
    @Column(nullable=false,unique = true, name="password")
    private String password;
    @CreatedDate
    @Column(name="created_at" ,nullable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate
    @Column(name="updated_at",nullable = false)
    private LocalDateTime updatedAt;
    private boolean isDeleted=false;
}
