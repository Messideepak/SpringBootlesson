package com.deepak.kiddo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Where;

@Entity
@Getter
@Setter
@Where(clause="is_deleted=false")
public class Product {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    private Integer id;
    @Column(nullable=false)
    private String firstName;
    @Column(nullable=false)
    private String lastName;

    private double price;
    private String category;
    private String description;
    @Column(unique=true)
    private String email;
    private boolean isDeleted=false;


    }
