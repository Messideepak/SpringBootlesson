package com.deepak.kiddo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="Position")
public class Position {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "position_id")
    private int id;
    @Column(name="position_name")
    private String name;
    @Column(name="position_department")
    private String department;
    @Column(name="position_salary")

    private Double salary;


}
